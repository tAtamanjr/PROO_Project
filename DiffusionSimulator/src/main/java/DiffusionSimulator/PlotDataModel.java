package DiffusionSimulator;

import java.util.*;

public class PlotDataModel implements Runnable {

    private ArrayList<Particle> inputData;
    private ArrayList<Double> energyData;
    private LinkedHashMap<Integer,Integer> energyHistogram;

    private double maxEnergy = 0;
    private int maxEnergyCount = 0;
    private int numberOfParticles = 0;

    private int xScalePoints = 10;
    private int yScalePoints = 10;

    public PlotDataModel(ArrayList<Particle> inputData, int xScalePoints, int yScalePoints) {

        this.inputData = new ArrayList<>(inputData);

        energyData = new ArrayList<>();

        energyHistogram = new LinkedHashMap<>();

        this.xScalePoints = xScalePoints;
        this.yScalePoints = yScalePoints;
        
        run();
    }

    //Getters

    public double getMaxEnergy() {
        return maxEnergy;
    }

    public int getNumberOfParticles() {
        return numberOfParticles;
    }

    public int getMaxEnergyCount() {
        return maxEnergyCount;
    }

    public LinkedHashMap<Integer,Integer> getEnergyMap() {
        return energyHistogram;
    }

    public int getXScale() {
        return xScalePoints;
    }

    public int getYScale() {
        return yScalePoints;
    }

    private void calculateData() {

        inputData.forEach(particle -> energyData.add((particle.mass * (Math.pow(particle.velocity.get(0), 2) + Math.pow(particle.velocity.get(1), 2)))/2));
        
        maxEnergy = Collections.max(energyData);

        numberOfParticles = inputData.size();

        //Add rescaled X points if not already present
        for (Double inputEnergyPoint : energyData) {
            if (!(energyHistogram.containsValue(inputEnergyPoint.intValue()))) {
                energyHistogram.put((int)((((double)xScalePoints)/maxEnergy)*inputEnergyPoint.doubleValue()), 0);
            }
        }

        //Assign Y values
        for(Integer energyScaleKey : energyHistogram.keySet()) {
            for (Double energyInputValue : energyData) {
                if ((int)((((double)xScalePoints)/maxEnergy)*energyInputValue.doubleValue()) == energyScaleKey) {
                    energyHistogram.put(energyScaleKey, energyHistogram.get(energyScaleKey) + 1);
                }
            }
        }

        Map.Entry<Integer,Integer> maxEnergyCountEntry = null;

        for(Map.Entry<Integer,Integer> energyCount : energyHistogram.entrySet()) {

			if (maxEnergyCountEntry == null || energyCount.getValue().compareTo(maxEnergyCountEntry.getValue()) > 0)
			{
				maxEnergyCountEntry = energyCount;
			}
		}

        maxEnergyCount = maxEnergyCountEntry.getValue();

        //Rescale Y
        for(Integer energyScaleKey : energyHistogram.keySet()) {
            energyHistogram.put(energyScaleKey, ((yScalePoints/maxEnergyCount) * energyHistogram.get(energyScaleKey)));
        }
    }

    @Override
    public void run() {
        calculateData();
    }
    
}