package edu.curtin.decorator;

public class FloodRiskDecorator extends StructureDecorator {
    private final double floodRisk;
    private final int floors;

    public FloodRiskDecorator(Structure base, double floodRisk, int floors) {
        super(base);
        this.floodRisk = floodRisk;
        this.floors = floors;
    }

    @Override
    public boolean canBuild() {
        if (floodRisk > 0 && floors < 2) return false;
        return super.canBuild();
    }

    @Override
    public double calculateCost() {
        return super.calculateCost() * (1 + floodRisk / 50);
    }

    @Override
    public String getReasonIfNotAllowed() {
        if (floodRisk > 0 && floors < 2) {
            return "Flood-risk requires at least 2 floors.";
        }
        return super.getReasonIfNotAllowed();
    }
}