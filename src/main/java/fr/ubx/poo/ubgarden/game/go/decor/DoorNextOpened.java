package fr.ubx.poo.ubgarden.game.go.decor;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.go.*;
import fr.ubx.poo.ubgarden.game.view.ImageResource;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;

public abstract class DoorNextOpened extends Decor implements Walkable {

    private boolean isOpen;  // Statut de la porte, ouverte ou fermée

    // Constructeur de la porte, elle est fermée par défaut
    public DoorNextOpened(Position position) {
        super(position);  // Appel au constructeur de la classe parent Decor
        this.isOpen = false;  // La porte est fermée au début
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

    // Vérifie si la porte est ouverte
    public boolean isOpen() {
        return isOpen;
    }

    // Implémentation de la méthode walkableBy() de l'interface Walkable
    @Override
    public boolean walkableBy(Gardener gardener) {
        return isOpen;  // Si la porte est ouverte, le jardinier peut passer, sinon non
    }


    public ImageResource getImageResource() {
        // Renvoie l'image de la porte ouverte ou fermée en fonction de son état
        return isOpen ? ImageResource.DOOR_OPENED : ImageResource.DOOR_CLOSED;
    }

    // Getter pour la position de la porte (hérité de la classe Decor)
    @Override
    public Position getPosition() {
        return super.getPosition();  // Retourne la position de la porte
    }
}
