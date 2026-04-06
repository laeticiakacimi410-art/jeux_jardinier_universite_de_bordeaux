/*
 * Copyright (c) 2020. Laurent Réveillère
 */

package fr.ubx.poo.ubgarden.game.go.decor.ground;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.go.decor.Decor;
import fr.ubx.poo.ubgarden.game.go.personage.*;

public abstract class Ground extends Decor {
    private final boolean isWalkable;

    public Ground(Position position, boolean isWalkable) {
        super(position);
        this.isWalkable = isWalkable;
    }

    public boolean isWalkable() {
        return isWalkable;
    }

    @Override
    public boolean isWalkableBy(Gardener gardener) {
        return isWalkable;
    }

    @Override
    public int energyConsumptionWalk() {
        return isWalkable ? 5 : 0;
    }
}
