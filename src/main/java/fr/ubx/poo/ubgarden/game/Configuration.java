package fr.ubx.poo.ubgarden.game;

public record Configuration(
        int gardenerEnergy,
        int energyBoost,
        long energyRecoverDuration,
        long diseaseDuration,
        int waspMoveFrequency,
        int hornetMoveFrequency,
        int totalLevels
) {
    // Méthode pour récupérer l'énergie maximale du jardinier
    public int gardenerMaxEnergy() {
        return gardenerEnergy;
    }

    // Méthode pour récupérer le taux de récupération de l'énergie
    public int gardenerEnergyRecoverRate() {
        return (int)(energyRecoverDuration / 1000); // Converti en secondes
    }

    // Méthode pour récupérer la fréquence de mouvement des guêpes
    public int waspMoveFrequency() {
        return waspMoveFrequency;
    }

    // Méthode pour récupérer la fréquence de mouvement des frelons
    public int hornetMoveFrequency() {
        return hornetMoveFrequency;
    }

    // Méthode pour récupérer le gain d'énergie avec un "EnergyBoost"
    public int energyBoost() {
        return energyBoost;
    }

    // Méthode pour récupérer la durée de la maladie après avoir mangé un trognon
    public long diseaseDuration() {
        return diseaseDuration;
    }
    
    // Méthode pour récupérer le nombre total de niveaux
    public int getTotalLevels() {
        return totalLevels;
    }
    
    // Méthode pour récupérer l'énergie du jardinier
    public int gardenerEnergy() {
        return gardenerEnergy;
    }
    
    // Méthode pour récupérer la durée de récupération d'énergie
    public long energyRecoverDuration() {
        return energyRecoverDuration;
    }
    
    private static final int GRID_WIDTH = 18;
    private static final int GRID_HEIGHT = 8;

    public static int getGridWidth() {
        return GRID_WIDTH;
    }

    public static int getGridHeight() {
        return GRID_HEIGHT;
    }
}