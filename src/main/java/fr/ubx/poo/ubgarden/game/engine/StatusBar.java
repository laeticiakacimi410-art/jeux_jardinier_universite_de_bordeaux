/*
 * Copyright (c) 2020. Laurent Réveillère
 */

package fr.ubx.poo.ubgarden.game.engine;

import fr.ubx.poo.ubgarden.game.Game;
import fr.ubx.poo.ubgarden.game.view.ImageResource;
import fr.ubx.poo.ubgarden.game.view.ImageResourceFactory;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;
import javafx.scene.Group;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

public class StatusBar {
    public static final int height = 55; // Hauteur du panneau de statut
    private final HBox level = new HBox(); // Affichage du niveau de jeu (niveau actuel)

    private final Text energy = new Text(); // Texte pour afficher l'énergie
    private final Text diseaseLevel = new Text(); // Texte pour afficher le niveau de fatigue
    private final Text insecticideNumber = new Text(); // Texte pour afficher le nombre de bombes
    private final int gameLevel = 1; // Niveau de jeu (ici, il est fixé à 1)
    private final DropShadow ds = new DropShadow(); // Ombre portée pour les textes

    public StatusBar(Group root, int sceneWidth, int sceneHeight) {
        // Affichage du niveau de jeu
        level.getStyleClass().add("level");
        level.getChildren().add(new ImageView(ImageResourceFactory.getInstance().getDigit(gameLevel)));

        // Configuration de l'ombre portée pour les textes
        ds.setRadius(5.0);
        ds.setOffsetX(3.0);
        ds.setOffsetY(3.0);
        ds.setColor(Color.color(0.5f, 0.5f, 0.5f));

        // Création du groupe principal pour afficher les informations de statut
        HBox status = new HBox();
        status.getStyleClass().add("status");

        // Création de chaque groupe pour afficher l'insecticide, l'énergie et le niveau de fatigue
        HBox insecticideStatus = statusGroup(ImageResourceFactory.getInstance().get(ImageResource.INSECTICIDEBOMB), insecticideNumber);
        HBox energyStatus = statusGroup(ImageResourceFactory.getInstance().get(ImageResource.ENERGY), energy);
        HBox diseaseLevelStatus = statusGroup(ImageResourceFactory.getInstance().get(ImageResource.POISONED_APPLE), diseaseLevel);

        // Espacement entre les éléments dans la barre de statut
        status.setSpacing(40.0);
        status.getChildren().addAll(diseaseLevelStatus, insecticideStatus, energyStatus);

        // Création du panneau de statut final avec le niveau de jeu et le groupe de statut
        HBox hBox = new HBox();
        hBox.getChildren().addAll(level, status);
        hBox.getStyleClass().add("statusBar");
        hBox.relocate(0, sceneHeight); // Positionner le panneau en bas de l'écran
        hBox.setPrefSize(sceneWidth, height); // Taille du panneau
        root.getChildren().add(hBox); // Ajout du panneau au groupe racine
    }

    // Méthode pour créer chaque groupe (icône + texte)
    private HBox statusGroup(Image kind, Text number) {
        HBox group = new HBox();
        ImageView img = new ImageView(kind); // Image de l'icône associée
        group.setSpacing(3); // Espacement entre l'icône et le texte
        number.setEffect(ds); // Application de l'ombre portée au texte
        number.setCache(true);
        number.setFill(Color.BLACK); // Couleur du texte
        number.getStyleClass().add("number");
        group.getChildren().addAll(img, number); // Ajouter l'image et le texte dans le groupe
        return group;
    }

    // Mise à jour des informations du panneau de statut
    public void update(Game game) {
        Gardener gardener = game.getGardener(); // Récupération des informations du jardinier
        energy.setText(String.valueOf(gardener.getEnergy())); // Mise à jour de l'énergie
        diseaseLevel.setText(String.valueOf(gardener.getDiseaseLevel())); // Mise à jour du niveau de fatigue
        insecticideNumber.setText(String.valueOf(gardener.getBombs())); // Mise à jour du nombre de bombes
    }
}
