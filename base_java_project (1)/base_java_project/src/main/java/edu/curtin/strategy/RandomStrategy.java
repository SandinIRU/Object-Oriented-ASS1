package edu.curtin.strategy;

import java.util.Random;

import edu.curtin.app.App;
import edu.curtin.app.CityGrid;

public class RandomStrategy implements BuildStrategy {
    private final Random rand = new Random();

    @Override
    public boolean build(int row, int col, CityGrid cityGrid) {
        String[] materials = {"wood", "stone", "brick", "concrete"};
        String material = materials[rand.nextInt(materials.length)];

        int floors = rand.nextInt(5) + 1; // Floors: 1 to 5
        String[] foundations = {"slab", "stilts"};
        String foundation = foundations[rand.nextInt(foundations.length)];

        String result = App.canBuildStructure(row, col, floors, foundation, material);
        return result.startsWith("Structure can be built");
    }
}