package edu.curtin.decorator;

public abstract class StructureDecorator implements Structure {
    protected Structure base;

    public StructureDecorator(Structure base) {
        this.base = base;
    }

    @Override
    public boolean canBuild() {
        return base.canBuild();
    }

    @Override
    public double calculateCost() {
        return base.calculateCost();
    }

    @Override
    public String getReasonIfNotAllowed() {
        return base.getReasonIfNotAllowed();
    }
}