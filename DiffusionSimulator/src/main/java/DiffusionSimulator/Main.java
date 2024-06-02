package DiffusionSimulator;

import org.dyn4j.world.World;
import java.awt.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        World world = new World();
        System.out.println("Hello world!");

        ArrayList<Particle> input = new ArrayList<Particle>();

        for (int i = 0; i < 20000; i++) {
            Random m = new Random();
            Random vx = new Random();
            Random vy = new Random();

            input.add(new Particle(m.nextDouble()*1.0, vx.nextDouble()*10.0, vy.nextDouble()*10.0));
        }

        EventQueue.invokeLater(() -> {
            new PlotFrame("Particle Energy Plot",700,500, input);
        });


    }

}