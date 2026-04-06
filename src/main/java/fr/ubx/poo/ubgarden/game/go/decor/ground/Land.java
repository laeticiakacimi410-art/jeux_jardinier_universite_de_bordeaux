package fr.ubx.poo.ubgarden.game.go.decor.ground;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.view.ImageResource;
import fr.ubx.poo.ubgarden.game.go.decor.ground.Ground;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;
import fr.ubx.poo.ubgarden.game.go.Walkable;

public class Land extends Ground implements Walkable {

    public Land(Position position) {
        super(position, false);
    }
    public boolean walkableBy(Gardener gardener) {

        return false;
    }
    public String toString() {
        return "Land";
    }

    public ImageResource getImageResource() {
        return ImageResource.LAND;
    }
}
