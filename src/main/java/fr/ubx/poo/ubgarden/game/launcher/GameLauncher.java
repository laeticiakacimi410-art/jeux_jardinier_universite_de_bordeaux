package fr.ubx.poo.ubgarden.game.launcher;

import fr.ubx.poo.ubgarden.game.*;
import fr.ubx.poo.ubgarden.game.go.GameObject;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;
import javafx.scene.Group;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;
import java.util.Properties;

public class GameLauncher {

    private GameLauncher() {
    }

    public static GameLauncher getInstance() {
        return LoadSingleton.INSTANCE;
    }

    private int integerProperty(Properties properties, String name, int defaultValue) {
        return Integer.parseInt(properties.getProperty(name, Integer.toString(defaultValue)));
    }

    private boolean booleanProperty(Properties properties, String name, boolean defaultValue) {
        return Boolean.parseBoolean(properties.getProperty(name, Boolean.toString(defaultValue)));
    }

    private Configuration getConfiguration(Properties properties) {
        int waspMoveFrequency = integerProperty(properties, "waspMoveFrequency", 1);
        int hornetMoveFrequency = integerProperty(properties, "hornetMoveFrequency", 2);
        int gardenerEnergy = integerProperty(properties, "gardenerEnergy", 200);
        int energyBoost = integerProperty(properties, "energyBoost", 50);
        long energyRecoverDuration = integerProperty(properties, "energyRecoverDuration", 1_000);
        long diseaseDuration = integerProperty(properties, "diseaseDuration", 5_000);
        int totalLevels = integerProperty(properties, "levels", 3);

        return new Configuration(gardenerEnergy, energyBoost, energyRecoverDuration, diseaseDuration,
                waspMoveFrequency, hornetMoveFrequency, totalLevels);
    }

    // --- Charge la carte par défaut ---
    public Game load() {
        Properties emptyConfig = new Properties();
        MapLevel mapLevel = new MapLevelDefaultStart();

        int levelWidth = mapLevel.getWidth();
        int levelHeight = mapLevel.getHeight();

        Position gardenerPosition = mapLevel.getGardenerPosition();
        if (gardenerPosition == null)
            throw new RuntimeException("Gardener not found");

        Configuration configuration = getConfiguration(emptyConfig);

        Group root = new Group();
        int sceneWidth = levelWidth * 40;
        int sceneHeight = levelHeight * 40;

        World world = new World(null, 1, levelWidth, levelHeight);
        Game game = new Game(world, configuration, gardenerPosition, root, sceneWidth, sceneHeight);
        world.setGame(game);

        Level level = new Level(game, 1, mapLevel);
        world.loadLevel(level);

        return game;
    }

    // --- Méthode pour charger une carte depuis un fichier ---
    public Game load(File file) {
        try {
            Properties emptyConfig = new Properties();
            Path filePath = file.toPath();
            Group root = new Group();
            
            // Charger d'abord la carte
            Map<Position, GameObject> loadedGrid = MapLoader.load(null, filePath);
            
            // Calculer les dimensions
            int maxX = loadedGrid.keySet().stream().mapToInt(Position::x).max().orElse(0) + 1;
            int maxY = loadedGrid.keySet().stream().mapToInt(Position::y).max().orElse(0) + 1;
            int sceneWidth = maxX * 40;
            int sceneHeight = maxY * 40;
            
            // Trouver la position du jardinier
            Position gardenerPosition = new Position(1, 0, 0);
            for (var entry : loadedGrid.entrySet()) {
                if (entry.getValue() instanceof Gardener) {
                    gardenerPosition = entry.getKey();
                    break;
                }
            }
            
            Configuration configuration = getConfiguration(emptyConfig);
            World world = new World(null, 1, maxX, maxY);
            Game game = new Game(world, configuration, gardenerPosition, root, sceneWidth, sceneHeight);
            world.setGame(game);
            
            // Créer le niveau avec la carte chargée
            Level level = Level.fromMap(game, 1, loadedGrid);
            world.loadLevel(level);
            
            return game;

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur de chargement de la carte : " + e.getMessage());
        }
    }

    private static class LoadSingleton {
        static final GameLauncher INSTANCE = new GameLauncher();
    }

    public static void main(String[] args) {
        System.out.println("Utiliser GameLauncher.getInstance().load() ou load(File file)");
    }
}