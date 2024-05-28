package DiffusionSimulator.Simulation.Other;

public class SimulationParameters {
    public final int lspa;
    public final int rspa;

    public final double lsps;
    public final double lspm;
    public final double lspse;

    public final double rsps;
    public final double rspm;
    public final double rspse;

    public SimulationParameters(int lspa, int rspa,
                                double lsps, double lspm, double lspse,
                                double rsps, double rspm, double rspse) {
        this.lspa = lspa;
        this.rspa = rspa;

        this.lsps = lsps;
        this.lspm = lspm;
        this.lspse = lspse;

        this.rsps = rsps;
        this.rspm = rspm;
        this.rspse = rspse;
    }
}
