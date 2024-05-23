package DiffusionSimulator.SimulationClasses.Framework.Input;

import java.awt.Component;

public class BooleanStateKeyboardInputHandler extends AbstractKeyboardInputHandler {
	private boolean hasBeenHandled;
	private boolean active;

	public BooleanStateKeyboardInputHandler(Component component, int... keys) {
		super(component, keys);
		this.active = false;
		this.hasBeenHandled = false;
	}

	public boolean isActive() {
		return this.active;
	}

	public boolean isActiveButNotHandled() {
		if (this.hasBeenHandled)
			return false;

		return this.active;
	}

	public void setHasBeenHandled(boolean hasBeenHandled) {
		this.hasBeenHandled = hasBeenHandled;
	}

	protected void onKeyPressed() {
		super.onKeyPressed();
		
		boolean active = this.active;
		
		this.active = true;
		
		if (!active) {
			this.hasBeenHandled = false;
		}
	}
	
	protected void onKeyReleased() {
		super.onKeyReleased();
		this.active = false;
	}
}
