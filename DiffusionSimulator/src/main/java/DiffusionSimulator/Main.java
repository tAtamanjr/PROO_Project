package DiffusionSimulator;

import org.dyn4j.*;
import java.awt.*;
import javax.swing.*;
import java.util.*;

import DiffusionSimulator.*;

public class Main {
    public static void main(String[] args) {

        ArrayList<Particle> input = new ArrayList<Particle>();

        for (int i = 0; i < 100; i++) {
            Random m = new Random();
            Random vx = new Random();
            Random vy = new Random();

            input.add(new Particle(m.nextDouble()*1.0, vx.nextDouble()*10.0, vy.nextDouble()*10.0));
        }

        var a = new PlotDataModel(input, 700, 500);
        var b = a.getEnergyMap();

		EventQueue.invokeLater(() -> {			
			new PlotFrame("Particle Energy Plot",input);			
		});		
            

    }
}