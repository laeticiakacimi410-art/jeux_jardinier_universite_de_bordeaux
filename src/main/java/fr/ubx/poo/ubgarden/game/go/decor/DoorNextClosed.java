package fr.ubx.poo.ubgarden.game.go.decor;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;
import fr.ubx.poo.ubgarden.game.go.Walkable;
import fr.ubx.poo.ubgarden.game.view.ImageResource;

public class DoorNextClosed extends Decor implements Walkable {
    private boolean isOpen = false;

    public DoorNextClosed(Position position) {
        super(position);
    }

    public void open() {
        if (!isOpen) {
            this.isOpen = true;
            System.out.println("Porte ouverte à " + getPosition());
            setModified(true);  // Important pour rafraîchir l'affichage
        }
    }

    @Override
    public boolean walkableBy(Gardener gardener) {
        return isOpen;
    }

    @Override
    public String toString() {
        return isOpen ? "DoorNextOpened" : "DoorNextClosed";
    }

    public ImageResource getImageResource() {
        return isOpen ? ImageResource.DOOR_OPENED : ImageResource.DOOR_CLOSED;
    }

    @Override
    public void update(long now) {
        super.update(now);
    }
}