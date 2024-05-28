package DiffusionSimulator.Simulation.Other;

public class SimulationParameters {
    private final int leftSideParticlesAmount;
    private final double leftSideParticlesSize;
    private final double leftSideParticlesMass;
    private final double leftSideParticlesSpeed;

    private final int rightSideParticlesAmount;
    private final double rightSideParticlesSize;
    private final double rightSideParticlesMass;
    private final double rightSideParticlesSpeed;

    public SimulationParameters(int leftSideParticlesAmount,
                                double leftSideParticlesSize,
                                double leftSideParticlesMass,
                                double leftSideParticlesSpeed,
                                int rightSideParticlesAmount,
                                double rightSideParticlesSize,
                                double rightSideParticlesMass,
                                double rightSideParticlesSpeed) {
        this.leftSideParticlesAmount = leftSideParticlesAmount;
        this.leftSideParticlesSize = leftSideParticlesSize;
        this.leftSideParticlesMass = leftSideParticlesMass;
        this.leftSideParticlesSpeed = leftSideParticlesSpeed;

        this.rightSideParticlesAmount = rightSideParticlesAmount;
        this.rightSideParticlesSize = rightSideParticlesSize;
        this.rightSideParticlesMass = rightSideParticlesMass;
        this.rightSideParticlesSpeed = rightSideParticlesSpeed;
    }

    public int getLeftSideParticlesAmount() {
        return this.leftSideParticlesAmount;
    }

    public double[] getLeftSideParticlesParameters() {
        return new double[] {
                this.leftSideParticlesSize,
                this.leftSideParticlesMass,
                this.leftSideParticlesSpeed
        };
    }

    public int getRightSideParticlesAmount() {
        return this.rightSideParticlesAmount;
    }

    public double[] getRightSideParticlesParameters() {
        return new double[] {
                this.rightSideParticlesSize,
                this.rightSideParticlesMass,
                this.rightSideParticlesSpeed
        };
    }
}
