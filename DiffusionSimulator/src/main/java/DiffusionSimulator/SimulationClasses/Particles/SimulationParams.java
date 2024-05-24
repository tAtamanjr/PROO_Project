package DiffusionSimulator.SimulationClasses.Particles;

public class SimulationParams {
    private final double[] particles1;
    private final double count1;

    private final double[] particles2;
    private final double count2;

    public SimulationParams(double size1, double mass1, double speed1, double count1,
                            double size2, double mass2, double speed2, double count2) {
        this.particles1 = new double[]{size1 / 2, mass1, speed1};
        this.count1 = count1;

        this.particles2 = new double[]{size2 / 2, mass2, speed2};
        this.count2 = count2;
    }

    public double[] getParticles1() {
        return this.particles1;
    }

    public double getCount1() {
        return this.count1;
    }

    public double[] getParticles2() {
        return this.particles2;
    }

    public double getCount2() {
        return this.count2;
    }
}
