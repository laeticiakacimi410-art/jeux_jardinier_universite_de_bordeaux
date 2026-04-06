/*
 * Copyright (c) 2020. Laurent Réveillère
 */

package fr.ubx.poo.ubgarden.game.go.decor;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;
import fr.ubx.poo.ubgarden.game.go.personage.Wasp;
import fr.ubx.poo.ubgarden.game.go.personage.Hornet;

public class Tree extends Decor {

    public Tree(Position position) {
        super(position);
    }

    @Override
    public boolean walkableBy(Gardener gardener) {
        return false;
    }

    public boolean walkableBy(Wasp wasp) {
        return false;
    }

    public boolean walkableBy(Hornet hornet) {
        return false;
    }

    @Override
    public String toString() {
        return "Tree";
    }
}
