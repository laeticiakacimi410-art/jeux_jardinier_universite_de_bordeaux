package fr.ubx.poo.ubgarden.game.go.decor;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.go.GameObject;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;
import fr.ubx.poo.ubgarden.game.Game;
import fr.ubx.poo.ubgarden.game.go.*;

public  class Hedgehog extends GameObject  {

    // Le constructeur de Hedgehog prend Game, Position et Decor
    public Hedgehog(Game game, Position position, Decor decor) {
        super(game, position);  // Appel au constructeur de la classe parente avec Game et Position
        // Décor peut être utilisé pour d'autres opérations si nécessaire
    }

    public void found() {
        System.out.println("Hedgehog found!");
        remove();  // Retirer le hérisson après qu'il ait été trouvé
    }
}

