package DiffusionSimulator.Simulation.SimulationMainClasses;

import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.setComponentSize;
import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.NANO_TO_BASE;

import static java.awt.Color.WHITE;
import static java.lang.Thread.sleep;
import static org.dyn4j.world.World.ZERO_GRAVITY;

import DiffusionSimulator.Simulation.SimulationObjects.Particle;
import DiffusionSimulator.SimulationClasses.Other.Input.BooleanStateKeyboardInputHandler;
import DiffusionSimulator.SimulationClasses.Other.Input.ToggleStateKeyboardInputHandler;
import org.dyn4j.dynamics.Body;

import org.dyn4j.world.World;

import javax.swing.*;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferStrategy;

public class SimulationPanel extends JPanel {
    private final SimulationModel model;
    private final World<Body> world;
    private final Canvas canvas;

    private boolean stopped;
    private long stepNumber;
    private long last;

    private final BooleanStateKeyboardInputHandler reset;
    private final ToggleStateKeyboardInputHandler printStepNumber;
    private final ToggleStateKeyboardInputHandler paused;
    private final ToggleStateKeyboardInputHandler step;

    public SimulationPanel(SimulationModel model, World<Body> world) {
        this.model = model;

        this.world = world;
        this.world.setGravity(ZERO_GRAVITY);

        this.canvas = new Canvas();
        setComponentSize(this.canvas, new Dimension(600, 600));

        this.add(this.canvas);
        this.canvas.requestFocus();

        this.printStepNumber = new ToggleStateKeyboardInputHandler(this.canvas, KeyEvent.VK_1);
        this.reset = new BooleanStateKeyboardInputHandler(this.canvas, KeyEvent.VK_R);
        this.paused = new ToggleStateKeyboardInputHandler(this.canvas, KeyEvent.VK_SPACE);
        this.step = new ToggleStateKeyboardInputHandler(this.canvas, KeyEvent.VK_ENTER);

        this.printStepNumber.install();
        this.paused.install();
        this.reset.install();
        this.step.install();

        this.step.setDependentBehaviorsAdditive(true);
        this.step.getDependentBehaviors().add(this.paused);

    }

    public void stop() {
        this.stopped = true;
    }

    public boolean isStopped() {
        return this.stopped;
    }

    public void reset() {
        this.last = System.nanoTime();
        this.stepNumber = 0;
        this.world.removeAllBodiesAndJoints();
        this.world.removeAllListeners();
        this.model.updateObjects();
    }

    public void run() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException |
                 UnsupportedLookAndFeelException e) {
            e.printStackTrace();
        }
        this.setVisible(true);
        this.start();
    }

    private void start() {
        this.model.updateObjects();

        this.last = System.nanoTime();

        this.canvas.setIgnoreRepaint(true);
        this.canvas.createBufferStrategy(2);

        Thread thread = new Thread(() -> {
            while (!this.stopped) {
                gameLoop();
                try {
                    sleep(5);
                } catch (InterruptedException ignored) {}
            }
        });

        thread.setDaemon(true);
        thread.start();
    }

    private void gameLoop() {
        Graphics2D g = (Graphics2D) this.canvas.getBufferStrategy().getDrawGraphics();

        this.transform(g);
        this.clear(g);

        long time = System.nanoTime();
        long diff = time - this.last;
        this.last = time;
        double elapsedTime = (double) diff / NANO_TO_BASE;

        AffineTransform tx = g.getTransform();
        g.translate(0, 0);
        this.render(g);
        g.setTransform(tx);

        if (!this.paused.isActive()) {
            if (this.world.update(elapsedTime)) {
                this.stepNumber++;
            }
        } else if (this.step.isActive()) {
            this.world.step(1);
            this.stepNumber++;
            this.step.setActive(false);
        }

        this.handleEvents();

        g.dispose();

        BufferStrategy strategy = this.canvas.getBufferStrategy();
        if (!strategy.contentsLost()) {
            strategy.show();
        }
        Toolkit.getDefaultToolkit().sync();
    }

    private void transform(Graphics2D g) {
        final int w = this.canvas.getWidth();
        final int h = this.canvas.getHeight();

        AffineTransform yFlip = AffineTransform.getScaleInstance(1, -1);
        AffineTransform move = AffineTransform.getTranslateInstance((double) w / 2, (double) -h / 2);
        g.transform(yFlip);
        g.transform(move);
    }

    private void clear(Graphics2D g) {
        final int w = this.canvas.getWidth();
        final int h = this.canvas.getHeight();

        g.setColor(WHITE);
        g.fillRect(-w / 2, -h / 2, w, h);
    }

    private void render(Graphics2D g) {
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (int i = 0; i < this.world.getBodyCount(); i++) {
            Body body = this.world.getBody(i);
            if (body instanceof Particle) {
                this.render(g, (Particle) body);
            }
        }
    }

    private void render(Graphics2D g, Particle particle) {
        particle.render(g);
    }

    private void handleEvents() {
        if (this.printStepNumber.isActive()) {
            this.printStepNumber.setActive(false);
            System.out.println("Step №" + this.stepNumber);
        }
        if (this.reset.isActiveButNotHandled()) {
            this.reset.setHasBeenHandled(true);
            this.reset();
        }
    }
}
