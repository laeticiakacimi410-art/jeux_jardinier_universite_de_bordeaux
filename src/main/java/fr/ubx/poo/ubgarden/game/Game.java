package fr.ubx.poo.ubgarden.game;

import fr.ubx.poo.ubgarden.game.go.personage.Wasp;
import fr.ubx.poo.ubgarden.game.go.personage.Hornet;
import java.util.ArrayList;
import java.util.List;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;
import fr.ubx.poo.ubgarden.game.go.GameObject;
import fr.ubx.poo.ubgarden.game.go.decor.*;
import fr.ubx.poo.ubgarden.game.engine.StatusBar;
import fr.ubx.poo.ubgarden.game.nest.NestWasp;
import fr.ubx.poo.ubgarden.game.nest.NestHornet;
import fr.ubx.poo.ubgarden.game.launcher.MapLevel;
import javafx.scene.Group;
import java.io.IOException;
import fr.ubx.poo.ubgarden.game.go.bonus.Carrots;

public class Game {
    private final Configuration configuration;
    private World world;
    private Gardener gardener;
    private boolean switchLevelRequested = false;
    private int switchLevel;
    private boolean gameOver = false;
    private boolean victory = false;
    private final StatusBar statusBar;
    private boolean hedgehogFound = false;
    private int totalCarrots = 0;
    private int collectedCarrots = 0;
    
    // Listes pour les guêpes et frelons
    private final List<Wasp> wasps = new ArrayList<>();
    private final List<Hornet> hornets = new ArrayList<>();
    
    // Gestion des niveaux
    private int currentLevel = 1;
    private int totalLevels;
    private final List<Level> levels = new ArrayList<>();

    public Game(World world, Configuration configuration, Position gardenerPosition, Group root, int sceneWidth, int sceneHeight) {
        this.configuration = configuration;
        this.world = world;
        this.gardener = new Gardener(this, gardenerPosition);
        this.statusBar = new StatusBar(root, sceneWidth, sceneHeight);
        this.totalLevels = configuration.getTotalLevels();
    }

    // ----------------- GETTERS ------------------

    public World getWorld() {
        return world;
    }

    public Configuration configuration() {
        return configuration;
    }

    public Gardener getGardener() {
        return gardener;
    }

    public World world() {
        return world;
    }

    public boolean isSwitchLevelRequested() {
        return switchLevelRequested;
    }

    public int getSwitchLevel() {
        return switchLevel;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isVictory() {
        return victory;
    }

    public boolean isHedgehogFound() {
        return hedgehogFound;
    }

    public void setGardener(Gardener gardener) {
        this.gardener = gardener;
    }
    
    // ----------------- GETTERS ET SETTERS POUR WASPS ET HORNETS ------------------
    
    public List<Wasp> getWasps() {
        return wasps;
    }
    
    public List<Hornet> getHornets() {
        return hornets;
    }
    
    public void addWasp(Wasp wasp) {
        wasps.add(wasp);
    }
    
    public void addHornet(Hornet hornet) {
        hornets.add(hornet);
    }

    // ----------------- GESTION DES NIVEAUX ------------------
    
    public void addLevel(Level level) {
        levels.add(level);
    }
    
    public void loadLevel(int levelNumber) {
        try {
            String levelFile = "maps/level" + levelNumber + ".properties";
            System.out.println("Chargement du niveau " + levelNumber + " depuis " + levelFile);
            MapLevel mapLevel = MapLevel.loadFromFile(levelFile);
            Level newLevel = new Level(this, levelNumber, mapLevel);
            
            // Ajouter le niveau à la liste
            if (levels.size() < levelNumber) {
                levels.add(newLevel);
            } else {
                levels.set(levelNumber - 1, newLevel);
            }
            
            // Mettre à jour le monde
            world.loadLevel(newLevel);
            
            // Réinitialiser les listes d'insectes
            wasps.clear();
            hornets.clear();
            
            // Recréer les insectes depuis le niveau
            for (GameObject obj : newLevel.getGrid().values()) {
                if (obj instanceof NestWasp) {
                    // Les guêpes sont déjà créées dans Level
                } else if (obj instanceof NestHornet) {
                    // Les frelons sont déjà créés dans Level
                }
            }
            
            // Réinitialiser le jardinier
            gardener = getGardener();
            if (gardener != null) {
                Position gardenerPos = newLevel.getGardenerPosition();
                if (gardenerPos != null) {
                    gardener.setPosition(gardenerPos);
                }
            }
            
            // Réinitialiser les compteurs
            collectedCarrots = 0;
            totalCarrots = 0;
            for (GameObject obj : newLevel.getGrid().values()) {
                if (obj instanceof Carrots || (obj instanceof Decor && ((Decor)obj).getBonus() instanceof Carrots)) {
                    totalCarrots++;
                }
            }
            
            System.out.println("Niveau " + levelNumber + " chargé avec " + totalCarrots + " carottes");
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement du niveau " + levelNumber);
            e.printStackTrace();
        }
    }
    
    public void nextLevel() {
        currentLevel++;
        if (currentLevel <= totalLevels) {
            switchLevelRequested = true;
            switchLevel = currentLevel;
            System.out.println("Passage au niveau " + currentLevel);
        } else {
            // Tous les niveaux sont terminés
            victory = true;
            gameOver = true;
            System.out.println("Félicitations ! Vous avez terminé tous les niveaux !");
        }
    }

    // ----------------- SWITCH LEVEL ------------------

    public void requestSwitchLevel(int level) {
        this.switchLevel = level;
        switchLevelRequested = true;
    }

    public void clearSwitchLevel() {
        switchLevelRequested = false;
    }

    // ----------------- GAME LOGIC ------------------

    public void setHedgehogFound(boolean found) {
        this.hedgehogFound = found;
        if (found) {
            this.victory = true;
            this.gameOver = true;
            System.out.println("Victoire ! Le hérisson a été trouvé !");
        }
    }

    public void checkVictory() {
        if (hedgehogFound || (collectedCarrots >= totalCarrots && totalCarrots > 0)) {
            this.victory = true;
            this.gameOver = true;
            System.out.println("Le jardinier a gagné !");
        }
    }

    public void checkDefeat() {
        if (gardener.getEnergy() <= 0) {
            this.gameOver = true;
            System.out.println("Défaite. Le jardinier est mort.");
        }
    }

    public void update(long now) {
        checkDefeat();
        checkVictory();
        statusBar.update(this);

        for (GameObject obj : world().getGrid().values()) {
            if (obj instanceof NestWasp) {
                ((NestWasp) obj).update(now);
            }
            if (obj instanceof NestHornet) {
                ((NestHornet) obj).update(now);
            }
        }
        gardener.update(now);
        
        // Mettre à jour les guêpes et frelons
        for (Wasp wasp : wasps) {
            wasp.update(now);
        }
        for (Hornet hornet : hornets) {
            hornet.update(now);
        }
    }

    // ----------------- CARROTS LOGIC ------------------

    public void incrementCarrots() {
        totalCarrots++;
    }

    public void collectCarrot() {
        collectedCarrots++;
        System.out.println("Carotte collectée (" + collectedCarrots + "/" + totalCarrots + ")");

        if (collectedCarrots >= totalCarrots && totalCarrots > 0) {
            System.out.println("Toutes les carottes sont collectées !");
            openDoors();
            checkVictory();
        }
    }

    public void openDoors() {
        System.out.println("Ouverture des portes...");
        for (GameObject obj : world().getGrid().values()) {
            if (obj instanceof DoorNextClosed door) {
                door.open();
                System.out.println("Porte ouverte à la position : " + door.getPosition());
            }
        }
    }

    
}