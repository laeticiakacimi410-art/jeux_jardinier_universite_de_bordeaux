package fr.ubx.poo.ubgarden.game.view;

import fr.ubx.poo.ubgarden.game.go.GameObject;
import fr.ubx.poo.ubgarden.game.go.bonus.*;
import fr.ubx.poo.ubgarden.game.go.decor.*;
import fr.ubx.poo.ubgarden.game.go.decor.ground.*;
import fr.ubx.poo.ubgarden.game.go.personage.*;
import fr.ubx.poo.ubgarden.game.nest.*;
import javafx.scene.image.Image;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import fr.ubx.poo.ubgarden.game.go.personage.Wasp;
import fr.ubx.poo.ubgarden.game.view.SpriteWasp;

import static fr.ubx.poo.ubgarden.game.view.ImageResource.*;

public final class SpriteFactory {

    public static Sprite create(Pane layer, GameObject gameObject) {
        ImageResourceFactory factory = ImageResourceFactory.getInstance();

        // Décor - Sol et éléments fixes
        if (gameObject instanceof Grass)
            return new Sprite(layer, factory.get(GRASS), gameObject);
        if (gameObject instanceof Land)
            return new Sprite(layer, factory.get(LAND), gameObject);
        if (gameObject instanceof Tree)
            return new Sprite(layer, factory.get(TREE), gameObject);
        if (gameObject instanceof Flowers)
            return new Sprite(layer, factory.get(FLOWERS), gameObject);
        if (gameObject instanceof Carrots)
            return new Sprite(layer, factory.get(CARROTS), gameObject);

        // Bonus
        if (gameObject instanceof PoisonedApple)
            return new Sprite(layer, factory.get(POISONED_APPLE), gameObject);
        if (gameObject instanceof Apple)
            return new Sprite(layer, factory.get(APPLE), gameObject);
        if (gameObject instanceof EnergyBoost)
            return createEnergyBoostSprite(layer, gameObject);
        if (gameObject instanceof InsecticideBomb)
            return new Sprite(layer, factory.get(INSECTICIDEBOMB), gameObject);

        // Portes
        if (gameObject instanceof DoorPrevOpened)
            return new Sprite(layer, factory.get(DOOR_OPENED), gameObject);
        if (gameObject instanceof DoorNextOpened)
            return new Sprite(layer, factory.get(DOOR_OPENED), gameObject);
        if (gameObject instanceof DoorNextClosed)
            return new Sprite(layer, factory.get(DOOR_CLOSED), gameObject);

        if (gameObject instanceof Wasp)
            return new SpriteWasp(layer, (Wasp) gameObject);

        // Personnages
        if (gameObject instanceof Gardener)
            return new Sprite(layer, factory.get(GARDENER_DOWN), gameObject);
        if (gameObject instanceof Hedgehog) {
            Image image = factory.get(ImageResource.HEDGEHOG);
            if (image == null) {
                System.err.println("Erreur: Image hedgehog.png manquante");
            }
            return new Sprite(layer, image, gameObject);
        }
        // Nids
        if (gameObject instanceof NestWasp)
            return new Sprite(layer, factory.get(NESTWASP), gameObject);
        if (gameObject instanceof NestHornet)
            return new Sprite(layer, factory.get(NESTHORNET), gameObject);

        // Pour le débogage - affiche un carré rouge pour les objets non reconnus
        System.err.println("Unsupported sprite for object: " + gameObject.getClass().getSimpleName());
        return createErrorSprite(layer, gameObject);
    }

    private static Sprite createEnergyBoostSprite(Pane layer, GameObject gameObject) {
        WritableImage image = new WritableImage(40, 40);
        PixelWriter writer = image.getPixelWriter();
        for (int x = 0; x < 40; x++) {
            for (int y = 0; y < 40; y++) {
                writer.setColor(x, y, Color.BLUE);
            }
        }
        return new Sprite(layer, image, gameObject);
    }

    private static Sprite createErrorSprite(Pane layer, GameObject gameObject) {
        WritableImage image = new WritableImage(40, 40);
        PixelWriter writer = image.getPixelWriter();
        for (int x = 0; x < 40; x++) {
            for (int y = 0; y < 40; y++) {
                writer.setColor(x, y, Color.RED);
            }
        }
        return new Sprite(layer, image, gameObject);
    }
}