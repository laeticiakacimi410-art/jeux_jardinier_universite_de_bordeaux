package fr.ubx.poo.ubgarden.game.launcher;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import fr.ubx.poo.ubgarden.game.Position;

import static fr.ubx.poo.ubgarden.game.launcher.MapEntity.Gardener;
import static fr.ubx.poo.ubgarden.game.launcher.MapEntity.Grass;

public class MapLevel {
    private final int width;
    private final int height;
    private final MapEntity[][] grid;
    private Position gardenerPosition = null;

    public MapLevel(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = new MapEntity[height][width];
    }


    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public MapEntity get(int i, int j) {
        return grid[j][i];
    }

    public void set(int i, int j, MapEntity mapEntity) {
        grid[j][i] = mapEntity;
    }

    public Position getGardenerPosition() {
        for (int i = 0; i < width; i++)
            for (int j = 0; j < height; j++)
                if (grid[j][i] == Gardener) {
                    if (gardenerPosition != null)
                        throw new RuntimeException("Multiple definition of gardener");
                    set(i, j, Grass);
                    gardenerPosition = new Position(1, i, j);
                }
        return gardenerPosition;
    }

    public boolean inside(Position position) {
        return position.x() >= 0 && position.x() < width
                && position.y() >= 0 && position.y() < height;
    }

    public static MapLevel loadFromFile(String filepath) throws IOException {
        Properties props = new Properties();
        try (InputStream input = MapLevel.class.getClassLoader().getResourceAsStream(filepath)) {
            if (input == null) {
                throw new FileNotFoundException("Fichier de niveau non trouvé : " + filepath);
            }
            props.load(input);
        }

        int width = Integer.parseInt(props.getProperty("width"));
        int height = Integer.parseInt(props.getProperty("height"));

        MapLevel mapLevel = new MapLevel(width, height);

        for (int y = 0; y < height; y++) {
            String line = props.getProperty("line" + y);
            if (line == null || line.length() != width) {
                throw new IllegalArgumentException("Ligne " + y + " invalide dans le fichier " + filepath);
            }
            for (int x = 0; x < width; x++) {
                char c = line.charAt(x);
                MapEntity entity = MapEntity.fromCode(c);
                mapLevel.set(x, y, entity);
            }
        }

        return mapLevel;
    }
    public MapLevel(String filepath) throws IOException {
        // Appel de loadFromFile pour charger la carte à partir d'un fichier
        MapLevel mapLevel = loadFromFile(filepath);
        this.width = mapLevel.width;
        this.height = mapLevel.height;
        this.grid = mapLevel.grid;
    }



}