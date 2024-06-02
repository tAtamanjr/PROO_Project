package DiffusionSimulator.Simulation.Other;

public record SimulationParameters(int leftAmount, int rightAmount,
                                   double leftSize, double leftMass, double leftSpeed,
                                   double rightSize, double rightMass, double rightSpeed) {
}
