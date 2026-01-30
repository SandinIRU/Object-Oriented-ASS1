package edu.curtin.decorator;

public interface Structure {
    boolean canBuild();
    double calculateCost();
    String getReasonIfNotAllowed();
}