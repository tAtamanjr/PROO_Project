package DiffusionSimulator.Framework;

import java.awt.image.BufferStrategy;

import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Line2D;

import java.awt.event.KeyEvent;

import static java.awt.Color.WHITE;
import java.awt.Graphics2D;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Point;

import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.UIManager;
import javax.swing.JFrame;

import DiffusionSimulator.Framework.Input.ToggleStateKeyboardInputHandler;
import DiffusionSimulator.Framework.Input.CodeExporter;
import DiffusionSimulator.Particles.Particle;

import org.dyn4j.collision.AxisAlignedBounds;
import org.dyn4j.collision.Bounds;

import org.dyn4j.dynamics.joint.DistanceJoint;
import org.dyn4j.dynamics.joint.PinJoint;
import org.dyn4j.dynamics.joint.Joint;

import org.dyn4j.geometry.Vector2;
import org.dyn4j.geometry.AABB;

import org.dyn4j.world.World;

public abstract class SimulationFrame extends JFrame {
    public static final double NANO_TO_BASE = 1.0e9;

    protected final Canvas canvas;
    protected final World<Particle> world;
    private final Camera camera;

    private boolean stopped;
    private long last;
    private long stepNumber;

    private final ToggleStateKeyboardInputHandler paused;

    private final ToggleStateKeyboardInputHandler printStepNumber;
    private final ToggleStateKeyboardInputHandler printSimulation;

    public SimulationFrame(String name) {
        super(name);

        this.camera = new Camera();

        this.world = new World<>();

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Dimension size = new Dimension(800, 600);
        this.canvas = new Canvas();
        this.canvas.setPreferredSize(size);
        this.canvas.setMaximumSize(size);
        this.canvas.setMinimumSize(size);
        this.add(this.canvas);

        this.setResizable(false);
        this.pack();


        this.paused = new ToggleStateKeyboardInputHandler(this.canvas, KeyEvent.VK_SPACE);

        this.paused.install();

        this.printSimulation = new ToggleStateKeyboardInputHandler(this.canvas, KeyEvent.VK_NUMPAD0, KeyEvent.VK_0);
        this.printStepNumber = new ToggleStateKeyboardInputHandler(this.canvas, KeyEvent.VK_NUMPAD1, KeyEvent.VK_1);

        this.printSimulation.install();
        this.printStepNumber.install();

        this.canvas.requestFocus();
    }

    protected abstract void initializeWorld();
    protected abstract void initializeSettings();
    protected void initializeCamera(Camera camera) {
        camera.scale = 16.0;
        camera.offsetX = 0.0;
        camera.offsetY = 0.0;
    }
    private void initializeSimulation() {
        this.initializeCamera(this.camera);
        this.initializeWorld();
        this.initializeSettings();
    }

    private void start() {
        this.initializeSimulation();

        this.last = System.nanoTime();

        this.canvas.setIgnoreRepaint(true);
        this.canvas.createBufferStrategy(2);

        Thread thread = new Thread() {
            public void run() {
                while (!isStopped()) {
                    gameLoop();
                    try {
                        Thread.sleep(5);
                    } catch (InterruptedException ignored) {}
                }
            }
        };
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
        g.translate(this.camera.offsetX, this.camera.offsetY);
        this.render(g, elapsedTime);
        g.setTransform(tx);

        boolean stepped = this.world.update(elapsedTime);
        if (stepped) {
            this.stepNumber++;
        }

        this.handleEvents();

        g.dispose();

        BufferStrategy bs = this.canvas.getBufferStrategy();
        if (!bs.contentsLost()) {
            bs.show();
        }

        Toolkit.getDefaultToolkit().sync();
    }

    protected void transform(Graphics2D g) {
        final int w = this.canvas.getWidth();
        final int h = this.canvas.getHeight();

        AffineTransform yFlip = AffineTransform.getScaleInstance(1, -1);
        AffineTransform move = AffineTransform.getTranslateInstance((double) w / 2, (double) -h / 2);

        g.transform(yFlip);
        g.transform(move);
    }

    protected void clear(Graphics2D g) {
        final int w = this.canvas.getWidth();
        final int h = this.canvas.getHeight();

        g.setColor(WHITE);
        g.fillRect(-w / 2, -h / 2, w, h);
    }

    protected void render(Graphics2D g, double elapsedTime) {
        Bounds bounds = this.world.getBounds();
        if (bounds instanceof AxisAlignedBounds aab) {
            AABB aabb = aab.getBounds();
            Rectangle2D.Double ce = new Rectangle2D.Double(
                    aabb.getMinX() * this.camera.scale,
                    aabb.getMinY() * this.camera.scale,
                    aabb.getWidth() * this.camera.scale,
                    aabb.getHeight() * this.camera.scale);
            g.setColor(new Color(128, 0, 128));
            g.draw(ce);
        }

        for (int i = 0; i < this.world.getBodyCount(); i++) {
            Particle particle = this.world.getBody(i);
            this.render(g, elapsedTime, particle);
        }

        for (int i = 0; i < this.world.getJointCount(); i++) {
            Joint<Particle> j = this.world.getJoint(i);
            if (j instanceof DistanceJoint<Particle> dj) {
                Line2D.Double vn = new Line2D.Double(
                        dj.getAnchor1().x * this.camera.scale,
                        dj.getAnchor1().y * this.camera.scale,
                        dj.getAnchor2().x * this.camera.scale,
                        dj.getAnchor2().y * this.camera.scale);
                double target = dj.getRestDistance();
                double val = Math.abs(target - dj.getAnchor1().distance(dj.getAnchor2())) * 100;
                int red = (int)Math.floor(Math.min(val, 255));
                g.setColor(new Color(red, 0, 0));
                g.draw(vn);
            } else if (j instanceof PinJoint<Particle> pj) {
                Line2D.Double vn = new Line2D.Double(
                        pj.getTarget().x * this.camera.scale,
                        pj.getTarget().y * this.camera.scale,
                        pj.getAnchor().x * this.camera.scale,
                        pj.getAnchor().y * this.camera.scale);
                double max = pj.getMaximumSpringForce();
                if (!pj.isSpringEnabled() ) {
                    max = pj.getMaximumCorrectionForce();
                }
                double val = pj.getReactionForce(this.world.getTimeStep().getInverseDeltaTime()).getMagnitude();
                int red = (int)Math.floor((val / max) * 255);
                g.setColor(new Color(red, 0, 0));
                g.draw(vn);
            }
        }
    }

    protected void render(Graphics2D g, double elapsedTime, Particle particle) {
        particle.render(g, elapsedTime);
    }

    protected Vector2 toWorldCoordinates(Point p) {
        return this.camera.toWorldCoordinates(this.canvas.getWidth(), this.canvas.getHeight(), p);
    }

    protected void handleEvents() {
        if (this.printSimulation.isActive()) {
            this.printSimulation.setActive(false);
            System.out.println(this.toCode());
        }

        if (this.printStepNumber.isActive()) {
            this.printStepNumber.setActive(false);
            System.out.println("Step #" + this.stepNumber);
        }
    }

    public void stop() {
        this.stopped = true;
    }

    public boolean isStopped() {
        return this.stopped;
    }

    public void pause() {
        this.paused.setActive(true);
    }

    public void resume() {
        this.last = System.nanoTime();
        this.paused.setActive(false);
    }

    public boolean isPaused() {
        return this.paused.isActive();
    }

    public double getCameraScale() {
        return this.camera.scale;
    }

    public double getCameraOffsetX() {
        return this.camera.offsetX;
    }

    public double getCameraOffsetY() {
        return this.camera.offsetY;
    }

    public String toCode() {
        return CodeExporter.export(this.getName(), this.world);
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
}
