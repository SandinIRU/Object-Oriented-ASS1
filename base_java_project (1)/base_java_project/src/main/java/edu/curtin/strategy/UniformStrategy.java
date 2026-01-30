package edu.curtin.strategy;

import edu.curtin.app.App;
import edu.curtin.app.CityGrid;

public class UniformStrategy implements BuildStrategy {
    private final int floors;
    private final String foundation;
    private final String material;

    public UniformStrategy(int floors, String foundation, String material) {
        this.floors = floors;
        this.foundation = foundation;
        this.material = material;
    }

    @Override
    public boolean build(int row, int col, CityGrid cityGrid) {
        String result = App.canBuildStructure(row, col, floors, foundation, material);
        return result.startsWith("Structure can be built");
    }
}