package DiffusionSimulator;

import org.dyn4j.*;
import java.awt.*;
import java.util.ArrayList;

import DiffusionSimulator.*;

public class Main {
    public static void main(String[] args) {
        Particle p1 = new Particle(2.2, 3.5, 10);
        Particle p2 = new Particle(6, 3.5, 780);
        Particle p3 = new Particle(12.5, 3.78, 20.1);
        ArrayList<Particle> input = new ArrayList<Particle>();
        input.add(p1);
        input.add(p2);
        input.add(p3);
        Plotter wykres = new Plotter(200);
        wykres.calculateData(input);
        var e = new ArrayList<>(wykres.getEnergyData());
        for (Double energy : e) {
            System.out.println(energy);
        }  
    }
}