package DiffusionSimulator.Simulation.SimulationMainClasses;

import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.setComponentSize;
import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.NANO_TO_BASE;

import static org.dyn4j.world.World.ZERO_GRAVITY;

import static java.awt.Color.WHITE;

import DiffusionSimulator.Simulation.SimulationObjects.Particle;

import org.dyn4j.dynamics.Body;

import org.dyn4j.world.World;

import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.UIManager;
import javax.swing.JPanel;

import java.awt.image.BufferStrategy;

import java.awt.geom.AffineTransform;

import java.awt.RenderingHints;
import java.awt.Graphics2D;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.Canvas;

public class SimulationPanel extends JPanel {
    private final SimulationModel model;
    private final World<Body> world;
    private final Canvas canvas;

    private boolean resetter = false;
    private boolean stopper = false;
    private boolean stepper = false;

    private long last;

    public SimulationPanel(SimulationModel model, World<Body> world) {
        this.model = model;

        this.world = world;
        this.world.setGravity(ZERO_GRAVITY);

        this.canvas = new Canvas();
        setComponentSize(this.canvas, new Dimension(600, 600));

        this.add(this.canvas);
        this.canvas.requestFocus();
    }

    public void reset() {
        this.last = System.nanoTime();
        this.world.removeAllBodiesAndJoints();
        this.world.removeAllListeners();
        this.model.updateObjects();
    }

    public void run() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e) {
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
            while (true) {
                gameLoop();
                try {
                    Thread.sleep(5);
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

        if (!this.stopper) {
            this.world.update(elapsedTime);
        } else if (this.stepper) {
            this.stepper = false;
            this.world.step(1);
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
        if (this.resetter) {
            this.resetter = false;
            this.reset();
        }
    }

    public void activateResetter() {
        this.resetter = true;
    }

    public void stop() {
        this.stopper = true;
    }

    public void resume() {
        this.stopper = false;
    }

    public void makeStep() {
        this.stepper = true;
    }
}
