package edu.curtin.decorator;

public class HeightLimitDecorator extends StructureDecorator {
    private final int limit;
    private final int floors;

    public HeightLimitDecorator(Structure base, int limit, int floors) {
        super(base);
        this.limit = limit;
        this.floors = floors;
    }

    @Override
    public boolean canBuild() {
        return floors <= limit && super.canBuild();
    }

    @Override
    public String getReasonIfNotAllowed() {
        if (floors > limit) {
            return "Height limit exceeded: Max = " + limit;
        }
        return super.getReasonIfNotAllowed();
    }
}