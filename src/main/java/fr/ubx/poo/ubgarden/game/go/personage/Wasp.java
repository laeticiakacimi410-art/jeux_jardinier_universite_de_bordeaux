package fr.ubx.poo.ubgarden.game.go.personage;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.Game;
import fr.ubx.poo.ubgarden.game.go.GameObject;
import fr.ubx.poo.ubgarden.game.Direction;
import fr.ubx.poo.ubgarden.game.go.Movable;
import fr.ubx.poo.ubgarden.game.go.WalkVisitor;
import fr.ubx.poo.ubgarden.game.go.decor.Tree;
import fr.ubx.poo.ubgarden.game.go.decor.ground.Grass;
import fr.ubx.poo.ubgarden.game.go.decor.ground.Land;
import fr.ubx.poo.ubgarden.game.nest.NestWasp;
import fr.ubx.poo.ubgarden.game.nest.NestHornet;

public class Wasp extends GameObject implements Movable, WalkVisitor {
    private Direction direction;
    private boolean moveRequested = false;
    private long lastMoveTime;
    private final int moveFrequency;
    private int life = 1;  // AJOUTER CETTE LIGNE

    public Wasp(Game game, Position position, int moveFrequency) {
        super(game, position);
        this.direction = Direction.random();
        this.moveFrequency = moveFrequency;
        this.lastMoveTime = System.nanoTime();
        this.life = 1;  // AJOUTER CETTE LIGNE
        System.out.println("Wasp créée à " + position + " avec fréquence: " + moveFrequency);
    }

    // AJOUTER CES DEUX MÉTHODES
    public void decreaseLife() {
        life--;
        System.out.println("Guêpe a perdu une vie, vie restante: " + life);
    }

    public boolean isDead() {
        return life <= 0;
    }

    public Direction getDirection() {
        return direction;
    }

    @Override
    public Position move(Direction direction) {
        Position nextPos = direction.nextPosition(getPosition());
        setPosition(nextPos);
        return nextPos;
    }

    @Override
    public boolean canMove(Direction direction) {
        Position nextPos = direction.nextPosition(getPosition());
        
        if (!game.world().inside(nextPos)) {
            return false;
        }
        
        GameObject next = game.world().get(nextPos);

        if (next == null) {
            return true;
        }

        if (next instanceof Gardener) {
            return true;
        }
        
        if (next instanceof NestWasp || next instanceof NestHornet) {
            return true;
        }
        
        if (next instanceof Grass || next instanceof Land) {
            return true;
        }

        if (next instanceof Tree) {
            return false;
        }

        return false;
    }

    public void requestMove(Direction direction) {
        if (direction != this.direction) {
            this.direction = direction;
            setModified(true);
        }
        moveRequested = true;
    }

   private Direction findDirectionToGardener() {
    Gardener gardener = game.getGardener();
    if (gardener == null) return null;
    
    Position gardenerPos = gardener.getPosition();
    Position myPos = getPosition();
    
    int dx = gardenerPos.x() - myPos.x();
    int dy = gardenerPos.y() - myPos.y();
    
    System.out.println("Wasp: ma position=" + myPos + ", jardinier=" + gardenerPos + ", dx=" + dx + ", dy=" + dy);
    
    // Si déjà sur le jardinier, piquer immédiatement
    if (dx == 0 && dy == 0) {
        System.out.println("Wasp: DÉJÀ SUR LE JARDINIER ! PIQÛRE !");
        gardener.sting(5);
        return null;
    }
    
    // Priorité à la direction avec la plus grande distance
    if (Math.abs(dx) > Math.abs(dy)) {
        if (dx > 0) {
            System.out.println("Wasp: direction choisie RIGHT");
            return Direction.RIGHT;
        }
        if (dx < 0) {
            System.out.println("Wasp: direction choisie LEFT");
            return Direction.LEFT;
        }
    } else {
        if (dy > 0) {
            System.out.println("Wasp: direction choisie DOWN");
            return Direction.DOWN;
        }
        if (dy < 0) {
            System.out.println("Wasp: direction choisie UP");
            return Direction.UP;
        }
    }
    return null;
}

    public void update(long now) {
        // Si la guêpe est morte, ne pas la mettre à jour
        if (isDead()) {
            return;
        }
        
        long elapsed = now - lastMoveTime;
        long requiredDelay = moveFrequency * 1_000_000_000L;
        
        if (elapsed > requiredDelay) {
            if (!moveRequested) {
                // Chercher d'abord la direction vers le jardinier
                Direction dirToGardener = findDirectionToGardener();
                if (dirToGardener != null && canMove(dirToGardener)) {
                    requestMove(dirToGardener);
                    System.out.println("Wasp: direction vers le jardinier trouvée: " + dirToGardener);
                } else {
                    // Sinon, essayer des directions aléatoires
                    for (int i = 0; i < 8; i++) {
                        Direction newDir = Direction.random();
                        if (canMove(newDir)) {
                            requestMove(newDir);
                            break;
                        }
                    }
                }
            }
            
            if (moveRequested) {
                if (canMove(direction)) {
                    doMove(direction);
                    System.out.println("Wasp bouge vers " + getPosition());
                } else {
                    moveRequested = false;
                }
            }
            lastMoveTime = now;
        }
    }
    public int getLife() {
    return life;
}


    public void doMove(Direction direction) {
    // Vérifier si je suis déjà sur le jardinier AVANT de bouger
    Gardener gardener = game.getGardener();
    if (gardener != null && getPosition().equals(gardener.getPosition())) {
        System.out.println("Wasp: JE SUIS DÉJÀ SUR LE JARDINIER ! PIQÛRE !");
        gardener.sting(5);
        // Ne pas bouger, rester sur place
        moveRequested = false;
        return;
    }
    
    Position nextPos = direction.nextPosition(getPosition());
    System.out.println("Wasp: doMove vers " + nextPos);
    
    GameObject obj = game.world().get(nextPos);
    System.out.println("Wasp: objet à la case = " + (obj == null ? "null" : obj.getClass().getSimpleName()));
    
    if (obj instanceof Gardener) {
        Gardener gardenerAtNext = (Gardener) obj;
        System.out.println("Wasp: PIQÛRE DÉTECTÉE SUR LA CASE SUIVANTE !");
        gardenerAtNext.sting(5);
    }
    
    setPosition(nextPos);
    moveRequested = false;
    setModified(true);
    
    // Vérifier APRÈS le mouvement si je suis sur le jardinier
    if (gardener != null && getPosition().equals(gardener.getPosition())) {
        System.out.println("Wasp: APRÈS MOUVEMENT - JE SUIS SUR LE JARDINIER ! PIQÛRE !");
        gardener.sting(5);
    }
}
}