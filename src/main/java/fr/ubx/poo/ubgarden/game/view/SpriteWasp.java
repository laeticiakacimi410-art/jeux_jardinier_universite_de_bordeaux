package fr.ubx.poo.ubgarden.game.view;

import fr.ubx.poo.ubgarden.game.go.personage.Wasp;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class SpriteWasp extends Sprite {
    private final Wasp wasp;

    public SpriteWasp(Pane layer, Wasp wasp) {
        super(layer, null, wasp);
        this.wasp = wasp;
    }

    @Override
    public void updateImage() {
        Image image;
        switch (wasp.getDirection()) {
            case UP:
                image = ImageResourceFactory.getInstance().get(ImageResource.WASP_UP);
                break;
            case RIGHT:
                image = ImageResourceFactory.getInstance().get(ImageResource.WASP_RIGHT);
                break;
            case DOWN:
                image = ImageResourceFactory.getInstance().get(ImageResource.WASP_DOWN);
                break;
            case LEFT:
                image = ImageResourceFactory.getInstance().get(ImageResource.WASP_LEFT);
                break;
            default:
                image = ImageResourceFactory.getInstance().get(ImageResource.WASP_DOWN);
                break;
        }
        setImage(image);
    }
}