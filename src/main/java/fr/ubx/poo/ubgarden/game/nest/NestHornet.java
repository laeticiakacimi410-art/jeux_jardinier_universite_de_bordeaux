package fr.ubx.poo.ubgarden.game.nest;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.go.decor.Decor;
import fr.ubx.poo.ubgarden.game.view.ImageResource;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;

public class NestHornet extends Decor {

    public NestHornet(Position position) {
        super(position);
    }


    public String toString() {
        return "NestHornet";
    }

    public ImageResource getImageResource() {
        return ImageResource.NESTHORNET;
    }

    public boolean walkableBy(Gardener gardener){return false;}
}
