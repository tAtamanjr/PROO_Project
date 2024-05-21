package DiffusionSimulator.Framework;

import DiffusionSimulator.Framework.Input.BooleanStateKeyboardInputHandler;
import DiffusionSimulator.Framework.Input.ToggleStateKeyboardInputHandler;

import org.dyn4j.dynamics.joint.DistanceJoint;
import org.dyn4j.dynamics.joint.PinJoint;
import org.dyn4j.dynamics.joint.Joint;

import org.dyn4j.world.World;

import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.UIManager;
import javax.swing.JFrame;

import java.awt.image.BufferStrategy;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.KeyEvent;

import java.awt.geom.AffineTransform;
import java.awt.geom.Line2D;

import static java.awt.Color.WHITE;

import java.awt.RenderingHints;
import java.awt.Graphics2D;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.Canvas;
import java.awt.Color;

public abstract class SimulationFrame extends JFrame {
	final double NANO_TO_BASE = 1.0e9;

	protected final World<SimulationBody> world;
	protected final Canvas canvas;

	private final Camera camera;

	private boolean stopped;
	private long stepNumber;
	private long last;

	private final ToggleStateKeyboardInputHandler printStepNumber;
	private final BooleanStateKeyboardInputHandler reset;
	private final ToggleStateKeyboardInputHandler paused;
	private final ToggleStateKeyboardInputHandler step;

	public SimulationFrame(String name) {
		super(name);
		
		this.camera = new Camera();
		this.world = new World<>();
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		this.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				stop();
				super.windowClosing(e);
			}
		});
		
		Dimension size = new Dimension(600, 600);
		
		this.canvas = new Canvas();
		this.canvas.setPreferredSize(size);
		this.canvas.setMinimumSize(size);
		this.canvas.setMaximumSize(size);
		
		this.add(this.canvas);

		this.setResizable(false);

		this.pack();
		
		this.canvas.requestFocus();
		this.paused = new ToggleStateKeyboardInputHandler(this.canvas, KeyEvent.VK_SPACE);
		this.step = new ToggleStateKeyboardInputHandler(this.canvas, KeyEvent.VK_ENTER);
		this.reset = new BooleanStateKeyboardInputHandler(this.canvas, KeyEvent.VK_R);

		this.paused.install();
		this.step.install();
		this.step.setDependentBehaviorsAdditive(true);
		this.step.getDependentBehaviors().add(this.paused);
		this.reset.install();
		this.printStepNumber = new ToggleStateKeyboardInputHandler(this.canvas, KeyEvent.VK_NUMPAD1, KeyEvent.VK_1);
		
		this.printStepNumber.install();
		
		this.printControls();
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
		this.initializeSettings();
		this.initializeWorld();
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

	protected abstract void initializeWorld();

	protected void initializeCamera(Camera camera) {
		camera.scale = 16.0;
		camera.offsetX = 0.0;
		camera.offsetY = 0.0;
	}
	
	private void printControl(String name, String input, String message) {
		System.out.printf("%1$-18s %2$-8s %3$s%n", name, input, message);
	}
	
	private void printControls() {
		System.out.println("Controls:");
		System.out.println("------------------------------------------------------------------------------");
		printControl("Name", "Input", "Description");
		System.out.println("------------------------------------------------------------------------------");
		printControl("Pause", "Space", "Use the space bar to pause/unpause");
		printControl("Step", "Enter", "Use the enter key to step the scene when paused");
		printControl("Reset", "r", "Use the r key to reset the simulation");
		printControl("Print Step", "1", "Use the 1 key to print the scene step number");
	}

	private void initializeSettings() {}

	private void initializeSimulation() {
		this.initializeCamera(this.camera);
		this.initializeSettings();
		this.initializeWorld();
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
		Graphics2D g = (Graphics2D)this.canvas.getBufferStrategy().getDrawGraphics();

		this.transform(g);
		
		this.clear(g);

        long time = System.nanoTime();
        long diff = time - this.last;
        this.last = time;
    	double elapsedTime = (double)diff / NANO_TO_BASE;

    	AffineTransform tx = g.getTransform();
		g.translate(this.camera.offsetX, this.camera.offsetY);
		this.render(g);
		g.setTransform(tx);

		if (!this.paused.isActive()) {
	        boolean stepped = this.world.update(elapsedTime);
	        if (stepped) {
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
			SimulationBody body = this.world.getBody(i);
			this.render(g, body);
		}
		for (int i = 0; i < this.world.getJointCount(); i++) {
			Joint<SimulationBody> j = this.world.getJoint(i);
			if (j instanceof DistanceJoint<SimulationBody> dj) {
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
			} else if (j instanceof PinJoint<SimulationBody> pj) {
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

	private void render(Graphics2D g, SimulationBody body) {
		Color color = body.getColor();
		body.render(g, this.camera.scale, color);
	}

	private void handleEvents() {
		if (this.printStepNumber.isActive()) {
			this.printStepNumber.setActive(false);
			System.out.println("Step #" + this.stepNumber);
		}
		
		if (this.reset.isActiveButNotHandled()) {
			this.reset.setHasBeenHandled(true);
			this.reset();
		}
	}
}
