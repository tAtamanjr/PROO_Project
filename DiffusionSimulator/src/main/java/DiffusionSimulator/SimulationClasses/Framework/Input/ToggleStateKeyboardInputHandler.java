package DiffusionSimulator.SimulationClasses.Framework.Input;

import java.awt.Component;

public class ToggleStateKeyboardInputHandler extends AbstractKeyboardInputHandler {
	private boolean active;
	
	public ToggleStateKeyboardInputHandler(Component component, int... keys) {
		super(component, keys);
		this.active = false;
	}
	
	public void setActive(boolean flag) {
		this.active = flag;
	}

	public boolean isActive() {
		return this.active;
	}

	protected void onKeyPressed() {
		super.onKeyPressed();
		this.active = !this.active;
	}
}
