package fr.ubx.poo.ubgarden.game.go.bonus;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.go.decor.Decor;
import fr.ubx.poo.ubgarden.game.view.ImageResource;
import fr.ubx.poo.ubgarden.game.go.Pickupable;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;


public class PoisonedApple extends Bonus {

    public PoisonedApple(Position position, Decor decor) {
        super(position, decor);
    }


    public ImageResource getImageResource() {
        return ImageResource.POISONED_APPLE;  // Assurez-vous d'ajouter cette ressource dans ImageResource
    }

    @Override
    public void pickUpBy(Gardener gardener) {

        gardener.pickUp(this);
        remove();
    }
}
