import LightningSimulation.Settings.SettingHandler;
import LightningSimulation.Simulation.SimulationHandler;

public class Tests {
    public static void main(String[] args) {
        SimulationHandler testF = new SimulationHandler(new int[]{500, 500});
        SettingHandler testS = new SettingHandler();
        testF.show();
    }
}
