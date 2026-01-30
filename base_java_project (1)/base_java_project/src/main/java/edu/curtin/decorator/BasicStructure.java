package edu.curtin.decorator;

public class BasicStructure implements Structure {
    private int floors;
    private String material;
    private String terrain;

    public BasicStructure(int floors, String material, String terrain) {
        this.floors = floors;
        this.material = material;
        this.terrain = terrain;
    }

    @Override
    public boolean canBuild() {
        return !(terrain.equals("swampy") && material.equals("wood"));
    }

    @Override
    public double calculateCost() {
        double base = switch (material) {
            case "wood" -> 10000 * floors;
            case "stone" -> 50000 * floors;
            case "brick" -> 30000 * floors;
            case "concrete" -> 20000 * floors;
            default -> 0;
        };

        if (terrain.equals("swampy")) base += 20000 * floors;
        if (terrain.equals("rocky")) base += 50000;

        return base;
    }

    @Override
    public String getReasonIfNotAllowed() {
        if (terrain.equals("swampy") && material.equals("wood")) {
            return "Wood structure cannot be built in swamp.";
        }
        return "";
    }
}