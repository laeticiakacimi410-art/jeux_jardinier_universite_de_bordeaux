package fr.ubx.poo.ubgarden.game.go.personage;

import fr.ubx.poo.ubgarden.game.Direction;
import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.World;
import fr.ubx.poo.ubgarden.game.go.GameObject;
import fr.ubx.poo.ubgarden.game.go.Movable;
import fr.ubx.poo.ubgarden.game.go.decor.*;

public abstract class MovingCharacter extends GameObject implements Movable {

    protected Direction direction;
    protected boolean moveRequested = false;
    protected World world;

    public MovingCharacter(World world, Position position, Direction direction) {
        super(world.getGame(), position); // Updated to pass world.getGame()
        this.world = world;
        this.direction = direction;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public void requestMove() {
        moveRequested = true;
    }

    public boolean isMoveRequested() {
        return moveRequested;
    }

    public void doMove(Direction direction) {
        Position nextPos = direction.nextPosition(getPosition());
        if (world.inside(nextPos) && world.get(nextPos).isWalkable(this)) { // Corrected method names
            setPosition(nextPos);
        }
        this.direction = direction;
        moveRequested = false;
    }
}
