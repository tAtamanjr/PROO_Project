package DiffusionSimulator.Simulation.Graphs;

import DiffusionSimulator.Simulation.SimulationMainClasses.SimulationModel;

public class EnergyPlotData extends PlotData {
    public EnergyPlotData(SimulationModel model, int xScalePoints, int yScalePoints, int refreshPeriod) {
        super(model,xScalePoints,yScalePoints,refreshPeriod);
    }

    @Override
    protected void extractData() {
        inputData.forEach(particle -> extractedData.add((particle.mass() * (Math.pow(particle.velocity().x, 2) + Math.pow(particle.velocity().y, 2)))*6.24151/2));
    } 
}
