package fr.ubx.poo.ubgarden.game;

import fr.ubx.poo.ubgarden.game.go.GameObject;
import fr.ubx.poo.ubgarden.game.go.decor.Hedgehog;
import java.util.HashMap;
import java.util.Map;

public class World {
    private Game game;
    private Level currentLevel;
    private HashMap<Position, GameObject> grid;
    private int width;
    private int height;
    private Position hedgehogPosition;

    public World(Game game, int levels, int width, int height) {
        this.game = game;
        this.width = width;
        this.height = height;
        this.grid = new HashMap<>();
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public void loadLevel(Level level) {
        this.currentLevel = level;
        this.grid = level.getGrid();
        this.width = level.width();
        this.height = level.height();
        findHedgehogPosition();
    }

    public void put(int levelNumber, Map<Position, GameObject> levelGrid) {
        this.grid = new HashMap<>(levelGrid);
        this.width = levelGrid.keySet().stream().mapToInt(Position::x).max().orElse(0) + 1;
        this.height = levelGrid.keySet().stream().mapToInt(Position::y).max().orElse(0) + 1;
        findHedgehogPosition();
    }

    private void findHedgehogPosition() {
        hedgehogPosition = null;
        for (var entry : grid.entrySet()) {
            if (entry.getValue() instanceof Hedgehog) {
                hedgehogPosition = entry.getKey();
                break;
            }
        }
    }

    public Position getHedgehogPosition() {
        return hedgehogPosition;
    }

    public boolean inside(Position position) {
        return position.x() >= 0 && position.x() < width
                && position.y() >= 0 && position.y() < height;
    }

    public GameObject get(Position position) {
        return grid.get(position);
    }

    public HashMap<Position, GameObject> getGrid() {
        return grid;
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public Game getGame() {
        return game;
    }
    
    public Level getCurrentLevel() {
        return currentLevel;
    }
}