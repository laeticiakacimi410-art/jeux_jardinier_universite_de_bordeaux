/*
 * Copyright (c) 2020. Laurent Réveillère
 */

package fr.ubx.poo.ubgarden.game.engine;

import fr.ubx.poo.ubgarden.game.Direction;
import fr.ubx.poo.ubgarden.game.Game;
import fr.ubx.poo.ubgarden.game.World;
import fr.ubx.poo.ubgarden.game.Position;
import fr.ubx.poo.ubgarden.game.go.GameObject;
import fr.ubx.poo.ubgarden.game.go.personage.Gardener;
import fr.ubx.poo.ubgarden.game.go.personage.Wasp;
import fr.ubx.poo.ubgarden.game.go.personage.Hornet;
import fr.ubx.poo.ubgarden.game.view.ImageResource;
import fr.ubx.poo.ubgarden.game.view.Sprite;
import fr.ubx.poo.ubgarden.game.view.SpriteFactory;
import fr.ubx.poo.ubgarden.game.view.SpriteGardener;
import fr.ubx.poo.ubgarden.game.view.SpriteHornet;
import fr.ubx.poo.ubgarden.game.view.SpriteWasp;
import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

import java.util.*;

public final class GameEngine {

    private static AnimationTimer gameLoop;
    private final Game game;
    private final Gardener gardener;
    private final List<Wasp> wasps = new ArrayList<>();
    private final List<Hornet> hornets = new ArrayList<>();
    private final List<Sprite> sprites = new LinkedList<>();
    private final Set<Sprite> cleanUpSprites = new HashSet<>();

    private final Scene scene;
    private StatusBar statusBar;
    private final Pane rootPane = new Pane();
    private final Group root = new Group();
    private final Pane layer = new Pane();
    private Input input;

    public GameEngine(Game game, Scene scene) {
        this.game = game;
        this.scene = scene;
        this.gardener = game.getGardener();
        initialize();
        buildAndSetGameLoop();
    }

    public Pane getRoot() {
        return rootPane;
    }

    private void initialize() {
        int height = game.world().height();
        int width = game.world().width();
        int sceneWidth = width * ImageResource.size;
        int sceneHeight = height * ImageResource.size;
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/css/application.css")).toExternalForm());
        input = new Input(scene);

        root.getChildren().clear();
        root.getChildren().add(layer);
        statusBar = new StatusBar(root, sceneWidth, sceneHeight);

        rootPane.getChildren().clear();
        rootPane.setPrefSize(sceneWidth, sceneHeight + StatusBar.height);
        rootPane.getChildren().add(root);

        // Charger les sprites pour les décors et bonus
        for (var entry : game.world().getGrid().entrySet()) {
            GameObject obj = entry.getValue();

            // Ne pas créer de sprites pour Wasp et Hornet ici car ils sont gérés séparément
            if (!(obj instanceof Wasp) && !(obj instanceof Hornet)) {
                sprites.add(SpriteFactory.create(layer, obj));
            }
            obj.setModified(true);

            var bonus = obj.getBonus();
            if (bonus != null) {
                sprites.add(SpriteFactory.create(layer, bonus));
                bonus.setModified(true);
            }
        }

        // Ajouter les guêpes depuis la liste de Game
        for (Wasp wasp : game.getWasps()) {
            wasps.add(wasp);
            sprites.add(new SpriteWasp(layer, wasp));
            System.out.println("Wasp sprite ajouté en position " + wasp.getPosition());
        }

        // Ajouter les frelons depuis la liste de Game
        for (Hornet hornet : game.getHornets()) {
            hornets.add(hornet);
            sprites.add(new SpriteHornet(layer, hornet));
            System.out.println("Hornet sprite ajouté en position " + hornet.getPosition());
        }

        sprites.add(new SpriteGardener(layer, gardener));
        resizeScene(sceneWidth, sceneHeight);
        
        System.out.println("=== Initialisation terminée ===");
        System.out.println("Nombre de wasps: " + wasps.size());
        System.out.println("Nombre de hornets: " + hornets.size());
        System.out.println("Nombre total de sprites: " + sprites.size());
    }

    void buildAndSetGameLoop() {
        gameLoop = new AnimationTimer() {
            public void handle(long now) {
                checkLevel();
                processInput();
                update(now);
                checkCollision();
                cleanupSprites();
                render();
                statusBar.update(game);
            }
        };
    }

    private void checkLevel() {
        if (game.isSwitchLevelRequested()) {
            // à compléter si tu as plusieurs niveaux
        }
    }

    private void checkCollision() {
        if (gardener.getPosition().equals(game.world().getHedgehogPosition())) {
            showMessage("Victoire ! Vous avez retrouvé le hérisson.", Color.GREEN);
            Platform.exit();
        }
        if (gardener.getEnergy() <= 0) {
            showMessage("Défaite. Le jardinier est mort.", Color.RED);
            Platform.exit();
        }
    }

    private void processInput() {
    if (input.isExit()) {
        gameLoop.stop();
        Platform.exit();
        System.exit(0);
    } else if (input.isMoveDown()) {
        gardener.requestMove(Direction.DOWN);
    } else if (input.isMoveLeft()) {
        gardener.requestMove(Direction.LEFT);
    } else if (input.isMoveRight()) {
        gardener.requestMove(Direction.RIGHT);
    } else if (input.isMoveUp()) {
        gardener.requestMove(Direction.UP);
    } else if (input.useInsecticide()) {  // AJOUTEZ CES LIGNES
        System.out.println(">>> GAMEENGINE: useInsecticide() appelée");
        gardener.useInsecticide();
    }
    input.clear();
}
    private void showMessage(String msg, Color color) {
        Text message = new Text(msg);
        message.setTextAlignment(TextAlignment.CENTER);
        message.setFont(new Font(60));
        message.setFill(color);

        StackPane pane = new StackPane(message);
        pane.setPrefSize(rootPane.getWidth(), rootPane.getHeight());
        rootPane.getChildren().clear();
        rootPane.getChildren().add(pane);

        new AnimationTimer() {
            public void handle(long now) {
                processInput();
            }
        }.start();
    }

    private void update(long now) {
        game.world().getGrid().values().forEach(decor -> decor.update(now));
        gardener.update(now);

        for (Wasp wasp : wasps) {
            wasp.update(now);
        }
        for (Hornet hornet : hornets) {
            hornet.update(now);
        }

        game.checkVictory();
        game.checkDefeat();
    }

    public void cleanupSprites() {
        sprites.forEach(sprite -> {
            if (sprite.getGameObject().isDeleted()) {
                cleanUpSprites.add(sprite);
            }
        });
        cleanUpSprites.forEach(Sprite::remove);
        sprites.removeAll(cleanUpSprites);
        cleanUpSprites.clear();
    }

    private void render() {
        sprites.forEach(Sprite::render);
    }

    public void start() {
        gameLoop.start();
    }

    private void resizeScene(int width, int height) {
        rootPane.setPrefSize(width, height + StatusBar.height);
        layer.setPrefSize(width, height);
        Platform.runLater(() -> scene.getWindow().sizeToScene());
    }
}