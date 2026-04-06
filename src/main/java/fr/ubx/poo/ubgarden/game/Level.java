package fr.ubx.poo.ubgarden.game;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.go.GameObject;
import fr.ubx.poo.ubgarden.game.go.bonus.*;
import fr.ubx.poo.ubgarden.game.go.decor.*;
import fr.ubx.poo.ubgarden.game.go.decor.Decor;
import fr.ubx.poo.ubgarden.game.go.decor.ground.*;
import fr.ubx.poo.ubgarden.game.go.personage.*;
import fr.ubx.poo.ubgarden.game.launcher.MapEntity;
import fr.ubx.poo.ubgarden.game.launcher.MapLevel;
import fr.ubx.poo.ubgarden.game.nest.*;
import java.util.Map;

import java.util.*;

public class Level {
    private final int level;
    private final int width;
    private final int height;
    private final HashMap<Position, GameObject> grid = new HashMap<>();
    private int remainingCarrots;
    private Position gardenerPosition;
    private final ArrayList<GameObject> doors = new ArrayList<>();

    // Constructeur unique
    public Level(Game game, int level, MapLevel mapLevel) {
        this.level = level;
        this.width = mapLevel.width();
        this.height = mapLevel.height();

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                Position pos = new Position(level, x, y);
                MapEntity entity = mapLevel.get(x, y);
                GameObject gameObj = createGameObject(game, pos, entity);

                if (gameObj != null) {
                    grid.put(pos, gameObj);

                    if (entity == MapEntity.Gardener) {
                        gardenerPosition = pos;
                        game.setGardener((Gardener) gameObj);
                    }

                    if (gameObj instanceof DoorNextOpened ||
                            gameObj instanceof DoorPrevOpened ||
                            gameObj instanceof DoorNextClosed) {
                        doors.add(gameObj);
                    }

                    if (entity == MapEntity.Carrots) {
                        remainingCarrots++;
                    }
                }
            }
        }
    }

    // Méthode statique pour créer un niveau depuis une Map
    public static Level fromMap(Game game, int level, Map<Position, GameObject> loadedGrid) {
        Level newLevel = new Level(game, level, new MapLevel(1, 1)); // Temporaire
        newLevel.grid.clear();
        newLevel.grid.putAll(loadedGrid);
        
        // Calculer les dimensions
        int newWidth = loadedGrid.keySet().stream().mapToInt(Position::x).max().orElse(0) + 1;
        int newHeight = loadedGrid.keySet().stream().mapToInt(Position::y).max().orElse(0) + 1;
        
        // Utiliser la réflexion pour modifier les champs finaux (ou les rendre non finaux)
        // Solution plus simple: rendre width et height non finaux
        try {
            java.lang.reflect.Field widthField = Level.class.getDeclaredField("width");
            java.lang.reflect.Field heightField = Level.class.getDeclaredField("height");
            widthField.setAccessible(true);
            heightField.setAccessible(true);
            widthField.set(newLevel, newWidth);
            heightField.set(newLevel, newHeight);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Analyser la grille
        for (var entry : loadedGrid.entrySet()) {
            GameObject obj = entry.getValue();
            
            if (obj instanceof Gardener) {
                newLevel.gardenerPosition = entry.getKey();
                game.setGardener((Gardener) obj);
            }
            
            if (obj instanceof DoorNextClosed || obj instanceof DoorNextOpened || obj instanceof DoorPrevOpened) {
                newLevel.doors.add(obj);
            }
            
            if (obj instanceof Carrots) {
                newLevel.remainingCarrots++;
            }
            
            if (obj instanceof Decor decor && decor.getBonus() instanceof Carrots) {
                newLevel.remainingCarrots++;
            }
        }
        
        return newLevel;
    }

    private GameObject createGameObject(Game game, Position pos, MapEntity entity) {
        System.out.println("Creating: " + entity + " at " + pos);

        switch(entity) {
            case Grass:
                return new Grass(pos);
            case Land:
                return new Land(pos);
            case Tree:
                return new Tree(pos);
            case Flowers:
                return new Flowers(pos);

            case Apple:
                Decor appleDecor = new Grass(pos);
                appleDecor.setBonus(new Apple(pos, appleDecor));
                return appleDecor;
            case PoisonedApple:
                Decor poisonedDecor = new Grass(pos);
                poisonedDecor.setBonus(new PoisonedApple(pos, poisonedDecor));
                return poisonedDecor;
            case Carrots:
                Decor carrotDecor = new Grass(pos);
                carrotDecor.setBonus(new Carrots(pos, carrotDecor));
                return carrotDecor;
            case InsecticideBomb:
                Decor bombDecor = new Grass(pos);
                bombDecor.setBonus(new InsecticideBomb(pos, bombDecor));
                return bombDecor;

            case Gardener:
                return new Gardener(game, pos);
            case Hedgehog:
                Decor decor = new Grass(pos);
                return new Hedgehog(game, pos, decor);

            case DoorNextOpened:
                System.out.println("DoorNextOpened non implémenté à la position " + pos);
                return new Grass(pos);
            case DoorPrevOpened:
                return new DoorPrevOpened(pos);
            case DoorNextClosed:
                return new DoorNextClosed(pos);

            case NestWasp:
                System.out.println("=== Détection d'un nid de guêpe à " + pos + " ===");
                NestWasp nestWasp = new NestWasp(game, pos, 1);
                Wasp wasp = new Wasp(game, pos, 1);
                game.addWasp(wasp);
                System.out.println("Guêpe créée à la position " + pos);
                return nestWasp;
                
            case NestHornet:
                System.out.println("=== Détection d'un nid de frelon à " + pos + " ===");
                NestHornet nestHornet = new NestHornet(pos);
                Hornet hornet = new Hornet(game, pos);
                game.addHornet(hornet);
                System.out.println("Frelon créé à la position " + pos);
                return nestHornet;

            default:
                System.err.println("Unsupported entity: " + entity);
                return null;
        }
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public GameObject get(Position position) {
        return grid.get(position);
    }

    public Collection<GameObject> values() {
        return grid.values();
    }

    public int getRemainingCarrots() {
        return remainingCarrots;
    }

    public void carrotPickedUp() {
        remainingCarrots--;
        checkDoors();
    }

    

public void checkDoors() {
    if (remainingCarrots == 0) {
        System.out.println("=== TOUTES LES CAROTTES COLLECTÉES ! OUVERTURE DES PORTES ===");
        for (GameObject door : doors) {
            if (door instanceof DoorNextClosed closedDoor) {
                closedDoor.open();
                System.out.println("Porte ouverte à " + closedDoor.getPosition());
            }
        }
    }
}

    public boolean inside(Position position) {
        return position.x() >= 0 && position.x() < width
                && position.y() >= 0 && position.y() < height;
    }

    public HashMap<Position, GameObject> getGrid() {
        return new HashMap<>(grid);
    }

    public Position getGardenerPosition() {
        return gardenerPosition;
    }
}