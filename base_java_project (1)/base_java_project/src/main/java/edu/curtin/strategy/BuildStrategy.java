package edu.curtin.strategy;

import edu.curtin.app.CityGrid;

public interface BuildStrategy {
    boolean build(int row, int col, CityGrid cityGrid); // Return true if structure can be built
}