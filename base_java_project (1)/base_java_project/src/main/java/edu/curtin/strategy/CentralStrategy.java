package edu.curtin.strategy;

import edu.curtin.app.CityGrid;

public class CentralStrategy implements BuildStrategy {
    @Override
    public boolean build(int row, int col, CityGrid cityGrid) {
        // Calculate the distance from the center of the grid
        double centerX = (cityGrid.getHeight() - 1) / 2.0;
        double centerY = (cityGrid.getWidth() - 1) / 2.0;
        double distance = Math.sqrt(Math.pow(row - centerX, 2) + Math.pow(col - centerY, 2));

        // Calculate number of floors as per spec
        int nFloors = (int) Math.round(1 + (20.0 / (distance + 1)));

        // Determine material based on distance
        String material;
        if (distance <= 2) {
            material = "concrete";
        } else if (distance <= 4) {
            material = "brick";
        } else if (distance <= 6) {
            material = "stone";
        } else {
            material = "wood";
        }

        String foundation = "slab"; // Always slab as per spec

        // Print build decision as required
        System.out.printf("Built at (%d, %d): %d floors, %s, %s foundation%n", row, col, nFloors, material, foundation);

        // Central strategy assumes build is always successful (as spec does not mention zoning check)
        return true;
    }
}