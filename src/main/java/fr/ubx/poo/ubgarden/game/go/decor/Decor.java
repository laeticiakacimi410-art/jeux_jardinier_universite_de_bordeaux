package fr.ubx.poo.ubgarden.game.go.decor;

import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.go.GameObject;
import fr.ubx.poo.ubgarden.game.go.Pickupable;
import fr.ubx.poo.ubgarden.game.go.Walkable;
import fr.ubx.poo.ubgarden.game.go.bonus.Bonus;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;

public class Decor extends GameObject implements Walkable, Pickupable {

    private Bonus bonus;

    public Decor(Position position) {
        super(position);
    }

    public Decor(Position position, Bonus bonus) {
        super(position);
        this.bonus = bonus;
    }

    public Bonus getBonus() {
        return bonus;
    }

    public void setBonus(Bonus bonus) {
        this.bonus = bonus;
    }

    @Override
    public boolean walkableBy(Gardener gardener) {
        return gardener.canWalkOn(this);  // Déléguer la décision de traversabilité à la méthode du jardinier
    }

    @Override
    public void update(long now) {
        super.update(now);
        if (bonus != null) bonus.update(now);
    }

    public void removeBonus() {
        this.bonus = null;
    }
    @Override
    public int energyConsumptionWalk() {
        return 0;  // Par défaut, le décor ne consomme pas d'énergie, mais chaque sous-classe peut redéfinir cette méthode.
    }

    // Méthode à redéfinir dans les sous-classes si besoin
    public boolean isWalkableBy(Gardener gardener) {
        return false;  // Par défaut, les objets de type Décor ne sont pas traversables.
    }
}
