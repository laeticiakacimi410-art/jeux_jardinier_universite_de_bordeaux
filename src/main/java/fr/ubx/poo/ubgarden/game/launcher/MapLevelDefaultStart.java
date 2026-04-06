package fr.ubx.poo.ubgarden.game.launcher;

import static fr.ubx.poo.ubgarden.game.launcher.MapEntity.*;

public class MapLevelDefaultStart extends MapLevel {

    private final static int width = 18;
    private final static int height = 8;
    private final MapEntity[][] level1 = {
            // Colonnes 0-17
            {Grass, Grass, Tree, Land, Land, Grass, NestWasp, Grass, Grass, Grass, Grass, Tree, Land, Land, Grass, NestWasp, Grass, Grass}, // Ligne 0
            {Grass, Grass, Grass, Flowers, Grass, Grass, Land, Land, InsecticideBomb, Grass, Gardener, Grass, Flowers, Grass, Grass, Land, Land, Grass}, // Ligne 1 - AJOUT D'UNE BOMBE
            {Grass, Grass, Grass, Grass, PoisonedApple, Grass, Land, Tree, Grass, Grass, Grass, Grass, Grass, PoisonedApple, Grass, Land, Hedgehog, Grass}, // Ligne 2
            {Grass, Tree, Grass, Tree, Grass, Grass, Grass, Grass, Grass, Grass, Tree, Grass, Tree, Grass, Grass, Grass, Grass, Grass}, // Ligne 3
            {Land, Land, Land, Grass, Apple, Grass, DoorNextClosed, Grass, Grass, Land, InsecticideBomb, Land, Grass, Apple, Grass, DoorNextClosed, Grass, Grass}, // Ligne 4
            {Grass, Tree, Tree, Carrots, Grass, Grass, DoorNextClosed, Grass, Grass, Grass, Tree, Tree, Tree, Grass, InsecticideBomb, DoorNextClosed, Grass, Grass}, // Ligne 5
            {Grass, Grass, Grass, Grass, Land, Grass, Grass, Grass, Grass, Grass, Grass, Grass, Grass, Carrots, Grass, Grass, Grass, Grass}, // Ligne 6
            {NestHornet, Grass, Tree, Grass, Grass, Grass, Grass, Grass, Grass, NestHornet, Grass, Tree, Grass, Grass, Grass, Grass, Grass, Grass}  // Ligne 7
    };

    public MapLevelDefaultStart() {
        super(width, height);
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                set(i, j, level1[j][i]);

                // Debug pour vérifier chaque élément
                if (level1[j][i] != Grass && level1[j][i] != Land) {
                    System.out.println("Element créé: " + level1[j][i] + " en (" + i + "," + j + ")");
                }
            }
        }
    }
}