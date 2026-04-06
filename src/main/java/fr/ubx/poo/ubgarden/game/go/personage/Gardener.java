package fr.ubx.poo.ubgarden.game.go.personage;

import fr.ubx.poo.ubgarden.game.Direction;
import fr.ubx.poo.ubgarden.game.Game;
import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.go.GameObject;
import fr.ubx.poo.ubgarden.game.go.Movable;
import fr.ubx.poo.ubgarden.game.go.PickupVisitor;
import fr.ubx.poo.ubgarden.game.go.WalkVisitor;
import fr.ubx.poo.ubgarden.game.go.bonus.*;
import fr.ubx.poo.ubgarden.game.go.decor.*;
import fr.ubx.poo.ubgarden.game.go.decor.ground.*;
import fr.ubx.poo.ubgarden.game.go.Pickupable;
import fr.ubx.poo.ubgarden.game.engine.Timer;

import java.util.List;

public class Gardener extends GameObject implements Movable, PickupVisitor, WalkVisitor {

    private int energy;
    private final int maxEnergy;
    private final int energyRecoverRate;
    private final Timer energyRecoverTimer;
    private Direction direction;
    private boolean moveRequested = false;
    private int diseaseLevel = 0;
    private int bombs = 3;
    private boolean alive = true;
    private long diseaseTimeLeft = 0;
    
    // Cooldown pour les piqûres
    private long lastStingTime = 0;
    private final long stingCooldown = 1_500_000_000L; // 1.5 secondes

    public Gardener(Game game, Position position) {
        super(game, position);
        this.direction = Direction.DOWN;
        this.energy = game.configuration().gardenerEnergy();
        this.maxEnergy = game.configuration().gardenerMaxEnergy();
        this.energyRecoverRate = game.configuration().gardenerEnergyRecoverRate();
        this.energyRecoverTimer = new Timer(game.configuration().energyRecoverDuration());
    }

    // Getters et Setters
    public int getDiseaseLevel() { return diseaseLevel; }
    public void setDiseaseLevel(int diseaseLevel) { this.diseaseLevel = diseaseLevel; }
    public int getBombs() { return bombs; }
    public void setBombs(int bombs) { this.bombs = bombs; }
    public int getEnergy() { return energy; }
    public void setEnergy(int energy) { this.energy = Math.min(maxEnergy, Math.max(0, energy)); }
    public int getMaxEnergy() { return maxEnergy; }
    public Direction getDirection() { return direction; }
    public int getEnergyRecoverRate() { return energyRecoverRate; }
    public boolean isMoveRequested() { return moveRequested; }
    public long getDiseaseTimeLeft() { return diseaseTimeLeft; }
    public boolean isAlive() { return alive && energy > 0; }
    public Game getGame() { return game; }

    // Méthodes de gestion de l'énergie et de la maladie
    public void recoverEnergy() {
        if (diseaseTimeLeft <= 0) {
            setEnergy(energy + energyRecoverRate);
        }
    }

    public void consumeEnergy(int amount) {
        setEnergy(energy - amount);
        if (energy <= 0) {
            die();
        }
    }

    // Gestion des déplacements
    public void requestMove(Direction direction) {
        if (direction != this.direction) {
            this.direction = direction;
            setModified(true);
        }
        moveRequested = true;
    }

    @Override
    public boolean canMove(Direction direction) {
        Position nextPos = direction.nextPosition(getPosition());
        if (!game.world().inside(nextPos)) return false;

        GameObject nextObj = game.world().getGrid().get(nextPos);

        if (nextObj == null) {
            return true;
        }

        // Autoriser marcher sur Decor walkable
        if (nextObj instanceof Decor decor) {
            return decor.walkableBy(this);
        }

        // Autoriser marcher sur un Hedgehog
        if (nextObj instanceof Hedgehog) {
            return true;
        }

        return false;
    }


    @Override
    public Position move(Direction direction) {
        Position nextPos = direction.nextPosition(getPosition());

        if (canMove(direction)) {
            setPosition(nextPos);

            GameObject obj = game.world().get(getPosition());

            if (obj == null) {
                System.out.println("Jardinier arrive sur une case vide !");
            } else {
                System.out.println("Jardinier arrive sur " + obj.getClass().getSimpleName());
            }

            if (obj instanceof Hedgehog) {
                System.out.println("Hérisson trouvé !");
                ((Hedgehog) obj).found();
                return getPosition();
            }

            if (obj != null) {
                if (obj instanceof Decor decor) {
                    if (decor.getBonus() != null) {
                        System.out.println("-> Bonus trouvé dans Decor : " + decor.getBonus().getClass().getSimpleName());
                        decor.getBonus().pickUpBy(this);
                        decor.removeBonus();
                        decor.setModified(true);
                    }
                } else if (obj instanceof Bonus bonus) {
                    System.out.println("-> Bonus trouvé directement : " + bonus.getClass().getSimpleName());
                    bonus.pickUpBy(this);
                    game.world().getGrid().remove(getPosition());
                    bonus.setModified(true);
                } else if (obj instanceof Pickupable pickupable) {
                    System.out.println("-> Pickupable trouvé : " + pickupable.getClass().getSimpleName());
                    pickupable.pickUpBy(this);
                }
            }
        }

        return getPosition();
    }


    private void handleObjectCollision(GameObject obj) {
        if (obj instanceof EnergyBoost) {
            pickUp((EnergyBoost) obj);
            obj.remove();
        } else if (obj instanceof InsecticideBomb) {
            pickUp((InsecticideBomb) obj);
            obj.remove();
        } else if (obj instanceof Hedgehog) {
            ((Hedgehog) obj).found();
        } else if (obj instanceof Carrots) {
            ((Carrots) obj).pickUpBy(this);
            obj.remove();
        } else if (obj instanceof Pickupable) {
            ((Pickupable) obj).pickUpBy(this);
            game.world().getGrid().remove(obj.getPosition());
        } else if (obj instanceof Decor) {
            ((Decor) obj).pickUpBy(this);
        }
    }

    // Gestion des ramassages de bonus
    @Override
    public void pickUp(EnergyBoost energyBoost) {
        setEnergy(energy + game.configuration().energyBoost());
        diseaseLevel = 1;
        diseaseTimeLeft = game.configuration().diseaseDuration();
    }

    public void pickUp(InsecticideBomb bomb) {
        bombs++;
        System.out.println("Bombe insecticide ramassée! Bombes: " + bombs);
    }

    public void pickUp(Carrots carrot) {
        game.collectCarrot();
    }

    public void pickUp(Apple apple) {
        setEnergy(energy + game.configuration().energyBoost());
        cureDisease();
    }

    public void pickUp(PoisonedApple poisonedApple) {
        diseaseLevel = 1;
        diseaseTimeLeft = game.configuration().diseaseDuration();
    }

    // Gestion de la maladie
    private void cureDisease() {
        diseaseLevel = 0;
        diseaseTimeLeft = 0;
    }

    // Gestion de la mort
    public void hurt(int damage) {
        if (!alive) return;
        consumeEnergy(damage);
    }

    public void hurt() {
        hurt(1);
    }
    
    // Méthode pour les piqûres des guêpes et frelons avec cooldown
    public void sting(int damage) {
        long now = System.nanoTime();
        
        // Vérifier le cooldown
        if (now - lastStingTime < stingCooldown) {
            System.out.println("Jardinier immunisé (cooldown) - piqûre ignorée");
            return;
        }
        lastStingTime = now;
        
        System.out.println("=== GARDENER STING: damage=" + damage + ", énergie avant=" + energy);
        if (!alive) return;
        this.energy = this.energy - damage;
        if (this.energy < 0) {
            this.energy = 0;
        }
        System.out.println("=== GARDENER STING: énergie après=" + energy);
        if (this.energy <= 0) {
            die();
        }
    }

    // Méthode pour utiliser l'insecticide
    public void useInsecticide() {
        System.out.println(">>> useInsecticide() appelée, bombes=" + bombs);
        if (bombs > 0) {
            bombs--;
            System.out.println("Insecticide utilisé! Bombes restantes: " + bombs);
            
            Position pos = getPosition();
            System.out.println("Position du jardinier: " + pos);
            
            // Tuer les insectes sur la case actuelle
            killInsectAt(pos);
            
            // Tuer les insectes dans les 4 directions
            for (Direction dir : Direction.values()) {
                Position adjacent = dir.nextPosition(pos);
                if (game.world().inside(adjacent)) {
                    System.out.println("Vérification case adjacente: " + adjacent);
                    killInsectAt(adjacent);
                }
            }
        } else {
            System.out.println("Plus d'insecticides! Bombes: " + bombs);
        }
    }

    private void killInsectAt(Position pos) {
        // Chercher dans la liste des guêpes
        List<Wasp> wasps = game.getWasps();
        for (int i = 0; i < wasps.size(); i++) {
            Wasp wasp = wasps.get(i);
            if (wasp.getPosition().equals(pos) && !wasp.isDead()) {
                wasp.decreaseLife();
                System.out.println("Guêpe touchée à " + pos + ", vie restante: " + wasp.getLife());
                if (wasp.isDead()) {
                    wasps.remove(i);
                    wasp.remove();
                    System.out.println("Guêpe tuée à " + pos);
                }
                return;
            }
        }
        
        // Chercher dans la liste des frelons
        List<Hornet> hornets = game.getHornets();
        for (int i = 0; i < hornets.size(); i++) {
            Hornet hornet = hornets.get(i);
            if (hornet.getPosition().equals(pos) && !hornet.isDead()) {
                hornet.decreaseLife();
                System.out.println("Frelon touché à " + pos + ", vie restante: " + hornet.getLife());
                if (hornet.isDead()) {
                    hornets.remove(i);
                    hornet.remove();
                    System.out.println("Frelon tué à " + pos);
                }
                return;
            }
        }
    }

    public void die() {
        alive = false;
        game.checkDefeat();
        System.out.println("Le jardinier est mort !");
    }

    // Mise à jour de l'état
    @Override
    public void update(long now) {
        if (moveRequested) {
            if (canMove(direction)) {
                Position nextPos = direction.nextPosition(getPosition());
                GameObject obj = game.world().get(nextPos);

                int energyCost = 1; // par défaut sur Grass

                if (obj instanceof Grass) {
                    energyCost = 1 * Math.max(1, diseaseLevel);
                } else if (obj instanceof Land) {
                    energyCost = 2 * Math.max(1, diseaseLevel);
                }

                consumeEnergy(energyCost);
                move(direction);
            }
            energyRecoverTimer.start();
            moveRequested = false;
        } else {
            energyRecoverTimer.update(now);

            if (!energyRecoverTimer.isRunning()) {
                recoverEnergy();
                energyRecoverTimer.start();
            }
        }

        updateDisease(now);
    }

    private void updateDisease(long now) {
        if (diseaseTimeLeft > 0) {
            diseaseTimeLeft -= now;
            if (diseaseTimeLeft <= 0) {
                cureDisease();
            }
        }
    }
}