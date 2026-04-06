package fr.ubx.poo.ubgarden.game.go.personage;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.go.GameObject;
import fr.ubx.poo.ubgarden.game.Game;
import fr.ubx.poo.ubgarden.game.Direction;
import fr.ubx.poo.ubgarden.game.go.Movable;
import fr.ubx.poo.ubgarden.game.go.WalkVisitor;
import fr.ubx.poo.ubgarden.game.go.WalkableHornet;
import fr.ubx.poo.ubgarden.game.engine.Timer;
import fr.ubx.poo.ubgarden.game.go.decor.Tree;
import fr.ubx.poo.ubgarden.game.go.decor.ground.Grass;
import fr.ubx.poo.ubgarden.game.go.decor.ground.Land;
import fr.ubx.poo.ubgarden.game.nest.NestWasp;
import fr.ubx.poo.ubgarden.game.nest.NestHornet;

public class Hornet extends GameObject implements Movable, WalkVisitor {
    private Direction direction;
    private boolean moveRequested = false;
    private final Timer moveTimer;
    private int life = 2;

    public Hornet(Game game, Position position) {
        super(game, position);
        this.direction = Direction.random();
        this.moveTimer = new Timer(game.configuration().hornetMoveFrequency());
        System.out.println("Hornet créée à " + position);
    }

    public int getLife() {
        return life;
    }

    public void decreaseLife() {
        life--;
    }

    public boolean isDead() {
        return life <= 0;
    }

    public Direction getDirection() {
        return direction;
    }

    @Override
    public Position move(Direction direction) {
        requestMove(direction);
        return direction.nextPosition(getPosition());
    }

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
        
        if (!game.world().inside(nextPos)) {
            return false;
        }
        
        GameObject obj = game.world().get(nextPos);
        
        if (obj == null) {
            return true;
        }
        
        if (obj instanceof Gardener) {
            return true;
        }
        
        if (obj instanceof NestWasp || obj instanceof NestHornet) {
            return true;
        }
        
        if (obj instanceof Grass || obj instanceof Land) {
            return true;
        }
        
        if (obj instanceof Tree) {
            return false;
        }
        
        if (obj instanceof WalkableHornet) {
            return ((WalkableHornet) obj).walkableByHornet(this);
        }
        
        return false;
    }

    private Direction findDirectionToGardener() {
        Gardener gardener = game.getGardener();
        if (gardener == null) return null;
        
        Position gardenerPos = gardener.getPosition();
        Position myPos = getPosition();
        
        int dx = gardenerPos.x() - myPos.x();
        int dy = gardenerPos.y() - myPos.y();
        
        System.out.println("Hornet: ma position=" + myPos + ", jardinier=" + gardenerPos + ", dx=" + dx + ", dy=" + dy);
        
        // Si déjà sur le jardinier, piquer immédiatement
        if (dx == 0 && dy == 0) {
            System.out.println("Hornet: DÉJÀ SUR LE JARDINIER ! PIQÛRE !");
            gardener.sting(15);
            return null;
        }
        
        // Priorité à la direction avec la plus grande distance
        if (Math.abs(dx) > Math.abs(dy)) {
            if (dx > 0) {
                System.out.println("Hornet: direction choisie RIGHT");
                return Direction.RIGHT;
            }
            if (dx < 0) {
                System.out.println("Hornet: direction choisie LEFT");
                return Direction.LEFT;
            }
        } else {
            if (dy > 0) {
                System.out.println("Hornet: direction choisie DOWN");
                return Direction.DOWN;
            }
            if (dy < 0) {
                System.out.println("Hornet: direction choisie UP");
                return Direction.UP;
            }
        }
        return null;
    }

    public void doMove(Direction direction) {
        Position nextPos = direction.nextPosition(getPosition());
        System.out.println("Hornet: doMove vers " + nextPos);
        
        GameObject obj = game.world().get(nextPos);
        System.out.println("Hornet: objet à la case = " + (obj == null ? "null" : obj.getClass().getSimpleName()));
        
        if (obj instanceof Gardener) {
            Gardener gardener = (Gardener) obj;
            System.out.println("Hornet: PIQÛRE DÉTECTÉE !");
            gardener.sting(15);
        }
        
        setPosition(nextPos);
        moveRequested = false;
        setModified(true);
        
        // Vérifier APRÈS le mouvement si je suis sur le jardinier
        Gardener gardener = game.getGardener();
        if (gardener != null && getPosition().equals(gardener.getPosition())) {
            System.out.println("Hornet: APRÈS MOUVEMENT - JE SUIS SUR LE JARDINIER ! PIQÛRE !");
            gardener.sting(15);
        }
    }

    @Override
    public void update(long now) {
        moveTimer.update(now);

        if (moveRequested) {
            if (canMove(direction)) {
                doMove(direction);
                moveTimer.start();
                System.out.println("Hornet bouge vers " + getPosition());
            } else {
                moveRequested = false;
            }
        } else {
            if (!moveTimer.isRunning()) {
                // Chercher d'abord la direction vers le jardinier
                Direction dirToGardener = findDirectionToGardener();
                if (dirToGardener != null && canMove(dirToGardener)) {
                    requestMove(dirToGardener);
                    System.out.println("Hornet: direction vers le jardinier trouvée: " + dirToGardener);
                } else {
                    // Sinon, direction aléatoire
                    requestMove(Direction.random());
                }
            }
        }
    }
}