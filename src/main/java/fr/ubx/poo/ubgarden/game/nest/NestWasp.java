package fr.ubx.poo.ubgarden.game.nest;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.go.decor.Decor;
import fr.ubx.poo.ubgarden.game.view.ImageResource;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;
import fr.ubx.poo.ubgarden.game.Game;

public class NestWasp extends Decor {
    private Game game; 
    private int waspMoveFrequency;  

    // Constructeur avec 3 arguments
    public NestWasp(Game game, Position position, int waspMoveFrequency) {
        super(position); 
        this.game = game;  
        this.waspMoveFrequency = waspMoveFrequency;  
    }


    public String toString() {
        return "NestWasp";
    }

    public ImageResource getImageResource() {
        return ImageResource.NESTWASP;
    }

    public boolean walkableBy(Gardener gardener) {
        return false;
    }
}