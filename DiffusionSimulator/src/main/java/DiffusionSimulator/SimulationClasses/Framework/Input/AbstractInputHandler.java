package DiffusionSimulator.SimulationClasses.Framework.Input;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractInputHandler implements InputHandler {
	private final List<InputHandler> dependentBehaviors;
	private final boolean enabled;
	private boolean additive;

	public AbstractInputHandler() {
		this.enabled = true;
		this.additive = false;
		this.dependentBehaviors = new ArrayList<InputHandler>();
	}
	
	public boolean isEnabled() {
		return this.enabled;
	}

	public List<InputHandler> getDependentBehaviors() {
		return this.dependentBehaviors;
	}
	
	public boolean isDependentBehaviorActive() {
		boolean result = false;
		for (InputHandler behavior : this.dependentBehaviors) {
			if (behavior.isActive()) {
				result = true;
			}
		}
		if (this.additive) return !result;
		return result;
	}

	public void setDependentBehaviorsAdditive(boolean flag) {
		this.additive = flag;
	}
}
