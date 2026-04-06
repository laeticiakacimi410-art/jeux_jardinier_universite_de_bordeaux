/*
 * Copyright (c) 2020. Laurent Réveillère
 */
package fr.ubx.poo.ubgarden.game.go.bonus;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.go.decor.Decor;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;

public class EnergyBoost extends Bonus {

    private final int value;

    public EnergyBoost(Position position, Decor decor, int value) {
        super(position, decor );
        this.value = value;
    }


    public int getValue() {
        return value;
    }

    public void pickUpBy(Gardener gardener) {
        gardener.pickUp(this); // Appel de la méthode de la classe Gardener pour appliquer le bonus d'énergie
    }
    public void apply(Gardener gardener) {
        // Augmente l'énergie du jardinier en respectant l'énergie maximale
        gardener.setEnergy(Math.min(gardener.getMaxEnergy(), gardener.getEnergy() + value));
    }
    @Override
    public String toString() {
        return "EnergyBoost";
    }
}
