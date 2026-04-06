/*
 * Copyright (c) 2020. Laurent Réveillère
 */

package fr.ubx.poo.ubgarden.game.go.decor.ground;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.view.ImageResource;
import fr.ubx.poo.ubgarden.game.go.decor.ground.Ground;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;
import fr.ubx.poo.ubgarden.game.go.Walkable;

public class Grass extends Ground implements Walkable {

    public Grass(Position position) {
        super(position, true);
    }

    @Override
    public boolean walkableBy(Gardener gardener) {
        return true;
    }

    @Override
    public String toString() {
        return "Grass";
    }


    public ImageResource getImageResource() {
        return ImageResource.GRASS;
    }

    @Override
    public int energyConsumptionWalk() {
        return 1;
    }
}
