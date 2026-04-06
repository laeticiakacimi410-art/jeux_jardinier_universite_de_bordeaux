package fr.ubx.poo.ubgarden.game.go.decor;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.go.*;
import fr.ubx.poo.ubgarden.game.view.ImageResource;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;

public class DoorPrevOpened extends Decor implements Walkable {

    private boolean isOpen;  // Statut de la porte, ouverte ou fermée

    // Constructeur de la porte, elle est fermée par défaut
    public DoorPrevOpened(Position position) {
        super(position);  // Appel au constructeur de la classe parent Decor
        this.isOpen = true;  // Cette porte est ouverte par défaut
    }

    // Méthode pour ouvrir la porte
    public void open() {
        if (!isOpen) {
            isOpen = true;
            System.out.println("La porte est maintenant ouverte!");
        } else {
            System.out.println("La porte est déjà ouverte.");
        }
    }

    // Méthode pour fermer la porte
    public void close() {
        if (isOpen) {
            isOpen = false;
            System.out.println("La porte est maintenant fermée.");
        } else {
            System.out.println("La porte est déjà fermée.");
        }
    }

    public boolean isOpen() {
        return isOpen;
    }

    @Override
    public boolean walkableBy(Gardener gardener) {
        return isOpen;
    }

    public ImageResource getImageResource() {
        return isOpen ? ImageResource.DOOR_OPENED : ImageResource.DOOR_CLOSED;
    }

    @Override
    public Position getPosition() {
        return super.getPosition();
    }

    @Override
    public void update(long now) {
        super.update(now);

    }
}
