package edu.curtin.decorator;

public class HeritageDecorator extends StructureDecorator {
    private final String requiredMaterial;
    private final String actualMaterial;

    public HeritageDecorator(Structure base, String requiredMaterial, String actualMaterial) {
        super(base);
        this.requiredMaterial = requiredMaterial;
        this.actualMaterial = actualMaterial;
    }

    @Override
    public boolean canBuild() {
        return requiredMaterial.equalsIgnoreCase(actualMaterial) && super.canBuild();
    }

    @Override
    public String getReasonIfNotAllowed() {
        if (!requiredMaterial.equalsIgnoreCase(actualMaterial)) {
            return "Heritage zone requires material: " + requiredMaterial;
        }
        return super.getReasonIfNotAllowed();
    }
}