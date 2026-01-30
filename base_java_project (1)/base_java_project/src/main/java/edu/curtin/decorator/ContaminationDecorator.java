package edu.curtin.decorator;

public class ContaminationDecorator extends StructureDecorator {
    public ContaminationDecorator(Structure base) {
        super(base);
    }

    @Override
    public double calculateCost() {
        return super.calculateCost() * 1.5;
    }
}