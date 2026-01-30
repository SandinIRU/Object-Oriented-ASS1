package edu.curtin.app;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CityGrid {
    private GridSquare[][] grid;
    private int height;
    private int width;

    public CityGrid(int height, int width) {
        this.height = height;
        this.width = width;
        grid = new GridSquare[height][width];
    }

    public void loadGridFromFile(String filename) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line = br.readLine(); // First line: dimensions
            if (line != null) {
                String[] dims = line.trim().split(",");
                if (dims.length == 2) {
                    try {
                        height = Integer.parseInt(dims[0]);
                        width = Integer.parseInt(dims[1]);
                        grid = new GridSquare[height][width];
                    } catch (NumberFormatException e) {
                        throw new IOException("Invalid grid dimensions.");
                    }
                } else {
                    throw new IOException("Missing grid dimensions.");
                }
            }

            int row = 0;
            while ((line = br.readLine()) != null && row < height) {
                String[] parts = line.trim().split(",");
                String terrain = parts[0].trim();
                GridSquare square = new GridSquare(terrain);

                for (int i = 1; i < parts.length; i++) {
                    String[] kv = parts[i].split("=");
                    if (kv.length == 2) {
                        switch (kv[0]) {
                            case "heritage" -> square.setHeritage(kv[1].trim());
                            case "height-limit" -> {
                                try {
                                    square.setHeightLimit(Integer.parseInt(kv[1].trim()));
                                } catch (NumberFormatException e) {
                                    System.out.println("Invalid height-limit at row " + row);
                                }
                            }
                            case "flood-risk" -> {
                                try {
                                    square.setFloodRisk(Double.parseDouble(kv[1].trim()));
                                } catch (NumberFormatException e) {
                                    System.out.println("Invalid flood-risk at row " + row);
                                }
                            }
                        }
                    } else if (parts[i].trim().equals("contamination")) {
                        square.setContaminated(true);
                    }
                }

                for (int col = 0; col < width; col++) {
                    grid[row][col] = square;
                }
                row++;
            }

        } catch (IOException e) {
            throw new IOException("Error reading grid file: " + e.getMessage());
        }
    }

    public String getTerrain(int row, int col) {
        if (isValid(row, col)) {
            return grid[row][col].getTerrain();
        }
        return null;
    }

    public String getZoningRules(int row, int col) {
        if (!isValid(row, col)) return "";

        StringBuilder sb = new StringBuilder();
        GridSquare square = grid[row][col];

        if (square.getHeritage() != null && !square.getHeritage().isEmpty()) {
            sb.append("heritage=").append(square.getHeritage()).append(",");
        }
        if (square.getHeightLimit() > 0) {
            sb.append("height-limit=").append(square.getHeightLimit()).append(",");
        }
        if (square.getFloodRisk() >= 0.0) {
            sb.append("flood-risk=").append(square.getFloodRisk()).append(",");
        }
        if (square.isContaminated()) {
            sb.append("contamination,");
        }

        return sb.toString();
    }

    public GridSquare getGridSquare(int row, int col) {
        return isValid(row, col) ? grid[row][col] : null;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    private boolean isValid(int row, int col) {
        return row >= 0 && row < height && col >= 0 && col < width;
    }
}