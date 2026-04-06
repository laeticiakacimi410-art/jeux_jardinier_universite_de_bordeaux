package fr.ubx.poo.ubgarden.game.go;

import fr.ubx.poo.ubgarden.game.go.decor.Decor;
import fr.ubx.poo.ubgarden.game.go.decor.Tree;
import fr.ubx.poo.ubgarden.game.go.decor.ground.*;
import fr.ubx.poo.ubgarden.game.go.decor.Hedgehog;
import fr.ubx.poo.ubgarden.game.go.decor.DoorNextClosed;
import fr.ubx.poo.ubgarden.game.go.decor.DoorNextOpened;
import fr.ubx.poo.ubgarden.game.go.decor.DoorPrevOpened;

public interface WalkVisitor {

    default boolean canWalkOn(Decor decor) {
        return true; // par défaut
    }

    default boolean canWalkOn(Tree tree) {
        return false;
    }

    default boolean canWalkOn(Grass grass) {
        return true;
    }

    default boolean canWalkOn(Flowers flowers) {
        return true;
    }

    default boolean canWalkOn(Land land) {
        return true;
    }

    default boolean canWalkOn(DoorNextClosed door) {
        return false; // fermé donc inaccessible
    }

    default boolean canWalkOn(DoorNextOpened door) {
        return true;
    }

    default boolean canWalkOn(DoorPrevOpened door) {
        return true;
    }

    default boolean canWalkOn(Hedgehog hedgehog){return true;}
    // Tu peux aussi ajouter Nest si le déplacement est concerné :
    default boolean canWalkOn(fr.ubx.poo.ubgarden.game.nest.NestHornet nest) {
        return false;
    }

    default boolean canWalkOn(fr.ubx.poo.ubgarden.game.nest.NestWasp nest) {
        return false;
    }
}
