package fr.ubx.poo.ubgarden.game.go.decor.ground;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.view.ImageResource;
import fr.ubx.poo.ubgarden.game.go.decor.ground.Ground;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;
import fr.ubx.poo.ubgarden.game.go.personage.Hornet;
import fr.ubx.poo.ubgarden.game.go.Walkable;

public class Flowers extends Ground implements Walkable {

    public Flowers(Position position) {
        super(position, false);  // false signifie que les fleurs ne sont pas traversables par défaut
    }

    @Override
    public boolean walkableBy(Gardener gardener) {
        // Les fleurs ne sont accessibles que par les insectes
        return false; // Les jardiniers ne peuvent pas marcher dessus
    }
    public boolean walkableBy(Hornet hornet)
    { return true;}

    public String toString() {
        return "Flowers";
    }

    public ImageResource getImageResource() {
        return ImageResource.FLOWERS;
    }
}
