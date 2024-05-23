package DiffusionSimulator.SimulationClasses.Framework.Input;

import java.util.List;

public interface InputHandler {
	boolean isEnabled();
	boolean isActive();
	void install();

	void setDependentBehaviorsAdditive(boolean flag);
	List<InputHandler> getDependentBehaviors();
	boolean isDependentBehaviorActive();
}
