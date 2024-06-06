package DiffusionSimulator.Simulation.Graphs;

import DiffusionSimulator.Simulation.SimulationMainClasses.SimulationModel;

public class VelocityPlotData extends PlotData {
    public VelocityPlotData(SimulationModel model, int xScalePoints, int yScalePoints, int refreshPeriod) {
        super(model,xScalePoints,yScalePoints,refreshPeriod);
    }

    @Override
    protected void extractData() {
        inputData.forEach(particle -> extractedData.add((Math.sqrt(Math.pow(particle.velocity().x, 2) + Math.pow(particle.velocity().y, 2)))/2));
    } 
}
