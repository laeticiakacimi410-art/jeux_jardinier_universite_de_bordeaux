package fr.ubx.poo.ubgarden.game.view;

import fr.ubx.poo.ubgarden.game.go.personage.Hornet;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class SpriteHornet extends Sprite {
    private final Hornet hornet;

    public SpriteHornet(Pane layer, Hornet hornet) {
        super(layer, null, hornet);
        this.hornet = hornet;
    }

    @Override
    public void updateImage() {
        Image image;
        switch (hornet.getDirection()) {
            case UP:
                image = ImageResourceFactory.getInstance().get(ImageResource.HORNET_UP);
                break;
            case RIGHT:
                image = ImageResourceFactory.getInstance().get(ImageResource.HORNET_RIGHT);
                break;
            case DOWN:
                image = ImageResourceFactory.getInstance().get(ImageResource.HORNET_DOWN);
                break;
            case LEFT:
                image = ImageResourceFactory.getInstance().get(ImageResource.HORNET_LEFT);
                break;
            default:
                image = ImageResourceFactory.getInstance().get(ImageResource.HORNET_DOWN);
                break;
        }
        setImage(image);
    }
}