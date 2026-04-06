package fr.ubx.poo.ubgarden.game.launcher;

import fr.ubx.poo.ubgarden.game.*;
import fr.ubx.poo.ubgarden.game.go.GameObject;
import fr.ubx.poo.ubgarden.game.go.decor.*;
import fr.ubx.poo.ubgarden.game.go.bonus.*;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;
import fr.ubx.poo.ubgarden.game.go.personage.Wasp;
import fr.ubx.poo.ubgarden.game.go.personage.Hornet;
import fr.ubx.poo.ubgarden.game.nest.NestHornet;
import fr.ubx.poo.ubgarden.game.nest.NestWasp;
import fr.ubx.poo.ubgarden.game.go.decor.ground.Land;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapLoader {

    public static Map<Position, GameObject> load(Game game, Path path) throws IOException {
        Map<Position, GameObject> grid = new HashMap<>();
        List<String> lines = Files.readAllLines(path);

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            for (int x = 0; x < line.length(); x++) {
                char c = line.charAt(x);
                Position pos = new Position(1, x, y); // Niveau 1

                MapEntity entity = MapEntity.fromCode(c);

                switch (entity) {
                    case Grass:
                    case Land:
                        // rien (le sol est déjà Land/Grass par défaut)
                        break;
                    case Tree:
                        grid.put(pos, new Tree(pos));
                        break;
                    case Carrots:
                        grid.put(pos, new Carrots(pos, new Land(pos)));
                        game.incrementCarrots();
                        break;
                    case Apple:
                        grid.put(pos, new Apple(pos, new Land(pos)));
                        break;
                    case PoisonedApple:
                        grid.put(pos, new PoisonedApple(pos, new Land(pos)));
                        break;
                    case InsecticideBomb:
                        grid.put(pos, new InsecticideBomb(pos, new Land(pos)));
                        break;
                    case Gardener:
                        game.setGardener(new Gardener(game, pos));
                        break;
                    case Hedgehog:
                        grid.put(pos, new Hedgehog(game, pos, new Land(pos)));
                        break;
                    case NestWasp:
                        System.out.println("=== Détection d'un nid de guêpe à " + pos + " ===");
                        grid.put(pos, new NestWasp(game, pos, 1));
                        Wasp wasp = new Wasp(game, pos, 1);
                        game.addWasp(wasp);
                        System.out.println("Guêpe créée à la position " + pos);
                        break;
                    case NestHornet:
                        System.out.println("=== Détection d'un nid de frelon à " + pos + " ===");
                        grid.put(pos, new NestHornet(pos));
                        Hornet hornet = new Hornet(game, pos);
                        game.addHornet(hornet);
                        System.out.println("Frelon créé à la position " + pos);
                        break;
                    case DoorNextClosed:
                        grid.put(pos, new DoorNextClosed(pos));
                        break;
                    case DoorNextOpened:
                        grid.put(pos, new DoorNextClosed(pos));
                        ((DoorNextClosed) grid.get(pos)).open();
                        break;
                    default:
                        System.err.println("Unsupported entity: " + entity);
                        break;
                }
            }
        }
        return grid;
    }
}