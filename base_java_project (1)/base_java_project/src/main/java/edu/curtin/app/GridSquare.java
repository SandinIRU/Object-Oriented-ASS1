package edu.curtin.app;

public class GridSquare {
    private String terrain;       // flat, swampy, rocky
    private String heritage;      // wood, stone, brick
    private int heightLimit;      // positive integer
    private double floodRisk;     // 0.0 to 100.0
    private boolean contaminated; // true if contamination exists

    public GridSquare(String terrain) {
        this.terrain = terrain;
        this.heritage = "";
        this.heightLimit = -1;
        this.floodRisk = -1.0;
        this.contaminated = false;
    }

    public String getTerrain() {
        return terrain;
    }

    public void setTerrain(String terrain) {
        this.terrain = terrain;
    }

    public String getHeritage() {
        return heritage;
    }

    public void setHeritage(String heritage) {
        this.heritage = heritage;
    }

    public int getHeightLimit() {
        return heightLimit;
    }

    public void setHeightLimit(int heightLimit) {
        this.heightLimit = heightLimit;
    }

    public double getFloodRisk() {
        return floodRisk;
    }

    public void setFloodRisk(double floodRisk) {
        this.floodRisk = floodRisk;
    }

    public boolean isContaminated() {
        return contaminated;
    }

    public void setContaminated(boolean contaminated) {
        this.contaminated = contaminated;
    }
}