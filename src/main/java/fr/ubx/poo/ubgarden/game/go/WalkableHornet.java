package fr.ubx.poo.ubgarden.game.go;

import fr.ubx.poo.ubgarden.game.go.personage.Hornet;

public interface WalkableHornet {
    /**
     * Checks whether the given {@link Hornet} can walk on this object.
     */
    boolean walkableByHornet(Hornet hornet);
}
