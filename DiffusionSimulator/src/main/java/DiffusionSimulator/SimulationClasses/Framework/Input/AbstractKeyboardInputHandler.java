package DiffusionSimulator.SimulationClasses.Framework.Input;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import java.awt.Component;

public abstract class AbstractKeyboardInputHandler extends AbstractInputHandler implements InputHandler {
	protected final Component component;
	protected final Key[] keys;
	
	private final KeyAdapter keyAdapter;

	public AbstractKeyboardInputHandler(Component component, int... keys) {
		this.component = component;
		this.keyAdapter = new CustomKeyListener();
		this.keys = new Key[keys.length];
		for (int i = 0; i < keys.length; i++) {
			this.keys[i] = new Key(keys[i]);
		}
		
	}

	public void install() {
		this.component.addKeyListener(this.keyAdapter);
	}

	protected void onKeyPressed() {
		
	}
	
	protected void onKeyReleased() {
		
	}

	private boolean isKeyMatch(int key, int modifiers) {
		for (Key value : this.keys) {
			if (value.key == key && value.modifiers == modifiers)
				return true;
		}
		return false;
	}

	private class CustomKeyListener extends KeyAdapter {
		public void keyPressed(KeyEvent e) {
			if (e.isConsumed()) return;
			if (isKeyMatch(e.getKeyCode(), e.getModifiersEx())) {
				if (isEnabled() && !isDependentBehaviorActive()) {
					onKeyPressed();
				}
			}
		}

		public void keyReleased(KeyEvent e) {
			if (e.isConsumed()) return;

			if (isKeyMatch(e.getKeyCode(), e.getModifiersEx())) {
				if (isEnabled() && !isDependentBehaviorActive()) {
					onKeyReleased();
				}
			}
		}
	}
}
