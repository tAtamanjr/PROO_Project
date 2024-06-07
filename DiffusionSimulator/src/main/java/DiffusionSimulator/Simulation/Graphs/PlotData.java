package DiffusionSimulator.Simulation.Graphs;

import DiffusionSimulator.Simulation.SimulationMainClasses.SimulationModel;
import DiffusionSimulator.Simulation.SimulationObjects.Particle;

import java.util.Collections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

import javax.swing.JOptionPane;
import javax.swing.JFrame;

abstract public class PlotData implements Runnable {
    protected SimulationModel model;
    protected HashSet<Particle> inputData;

    protected ArrayList<Double> extractedData;
    protected HashMap<Integer,Integer> plotPoints;

    protected double maxValue = 0;
    protected int maxValueCount = 0;
    protected int numberOfParticles = 0;

    protected int xScalePoints = 10;
    protected int yScalePoints = 10;

    protected JFrame view = null;
    protected int refreshPeriod = 5;

    protected double maxProcentage = 1;

    public PlotData(SimulationModel model, int xScalePoints, int yScalePoints, int refreshPeriod) {

        extractedData = new ArrayList<>();
        plotPoints = new HashMap<>();

        this.model = model;

        if (xScalePoints > 0) {
            this.xScalePoints = xScalePoints;
        }

        if (yScalePoints > 0) {
            this.yScalePoints = yScalePoints;
        }
        
        if (refreshPeriod > 0) {
            this.refreshPeriod = refreshPeriod;
        }
    }

    //Getters
    public double getMaxValue() {
        return maxValue;
    }

    public int getNumberOfParticles() {
        return numberOfParticles;
    }

    public int getMaxValueCount() {
        return maxValueCount;
    }

    public HashMap<Integer,Integer> getPlotPoints() {
        return plotPoints;
    }

    public int getXScale() {
        return xScalePoints;
    }

    public int getYScale() {
        return yScalePoints;
    }

    //Setters
    public void setView(JFrame v) { 
        view = v; 
    }

    public void setMaxProcentage(int newMax) {
        maxProcentage = (double)newMax/100.0;
    }

    protected void extractData() {
        inputData.forEach(particle -> extractedData.add(1.0));
    }

    protected void calculateData() {
        extractedData.clear();
        plotPoints.clear();

        inputData = model.getParticles();
        if (inputData == null) return;
        numberOfParticles = inputData.size();

        extractData();
        if (extractedData.isEmpty()) return;
        maxValue = Collections.max(extractedData);
        double tempMaxValue = maxValue*maxProcentage;
        //Add rescaled X points if not already present
        for (Double inputPoint : extractedData) {
            if (!(plotPoints.containsValue(inputPoint.intValue()))) {
                plotPoints.put((int)((((double)xScalePoints)/tempMaxValue)* inputPoint), 0);
            }
        }

        //Assign Y values
        for(Integer valueScaleKey : plotPoints.keySet()) {
            for (Double inputValue : extractedData) {
                if ((int)((((double)xScalePoints)/tempMaxValue)* inputValue) == valueScaleKey) {
                    plotPoints.put(valueScaleKey, plotPoints.get(valueScaleKey) + 1);
                }
            }
        }

        Map.Entry<Integer,Integer> maxValueCountEntry = null;

        for(Map.Entry<Integer,Integer> valueCount : plotPoints.entrySet()) {
			if (maxValueCountEntry == null || valueCount.getValue().compareTo(maxValueCountEntry.getValue()) > 0)
			{
				maxValueCountEntry = valueCount;
			}
		}

        assert maxValueCountEntry != null;
        maxValueCount = maxValueCountEntry.getValue();

        //Rescale Y
        plotPoints.replaceAll((k, v) -> ((yScalePoints / maxValueCount) * plotPoints.get(k)));
    }

    public void run() {
        while(true) {
            try {
                Thread.sleep(refreshPeriod);
            } 
            catch (InterruptedException ie) { 
                JOptionPane.showMessageDialog(new JFrame(), "Interruption has occurred!");
            }
            calculateData();
            view.repaint();
        }
    }   
}
