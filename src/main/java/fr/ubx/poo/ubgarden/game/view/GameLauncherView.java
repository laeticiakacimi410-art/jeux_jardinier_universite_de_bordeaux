package fr.ubx.poo.ubgarden.game.view;

import fr.ubx.poo.ubgarden.game.Game;
import fr.ubx.poo.ubgarden.game.engine.GameEngine;
import fr.ubx.poo.ubgarden.game.launcher.GameLauncher;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.input.KeyCombination;

import java.io.File;

public class GameLauncherView extends BorderPane {
    private final Stage primaryStage;
    private GameEngine currentGameEngine;
    private final FileChooser fileChooser = new FileChooser();

    public GameLauncherView(Stage stage) {
        this.primaryStage = stage;
        setupFileChooser();
        createUI();
        setupEventHandlers();
    }

    private void setupFileChooser() {
        fileChooser.setTitle("Charger une partie");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Fichiers UBGarden", "*.ubg"));
    }

    private void createUI() {
        // Menu Bar
        MenuBar menuBar = new MenuBar();

        // Game Menu
        Menu gameMenu = new Menu("Jeu");
        MenuItem loadGameItem = new MenuItem("Charger une partie...");
        MenuItem defaultGameItem = new MenuItem("Partie par défaut");
        MenuItem exitItem = new MenuItem("Quitter");
        exitItem.setAccelerator(KeyCombination.keyCombination("Ctrl+Q"));

        gameMenu.getItems().addAll(loadGameItem, defaultGameItem, new SeparatorMenuItem(), exitItem);

        // Tools Menu
        Menu toolsMenu = new Menu("Outils");
        MenuItem mapEditorItem = new MenuItem("Éditeur de carte");
        toolsMenu.getItems().addAll(mapEditorItem);

        menuBar.getMenus().addAll(gameMenu, toolsMenu);
        this.setTop(menuBar);

        // Center Content
        VBox welcomePane = new VBox(20);
        Text welcomeText = new Text("Bienvenue dans UBGarden 2025\n\n" +
                "Sélectionnez une option dans le menu 'Jeu'\n" +
                "pour commencer une nouvelle partie");
        welcomeText.setTextAlignment(TextAlignment.CENTER);
        welcomeText.getStyleClass().add("welcome-text");

        Button startDefaultBtn = new Button("Commencer une partie rapide");
        startDefaultBtn.setOnAction(e -> startDefaultGame());

        welcomePane.getChildren().addAll(welcomeText, startDefaultBtn);
        welcomePane.getStyleClass().add("welcome-pane");
        this.setCenter(welcomePane);
    }

    private void setupEventHandlers() {
        // Exit action already set in createUI()
    }

    private void loadGameFromFile() {
        File file = fileChooser.showOpenDialog(primaryStage);
        if (file != null) {
            try {
                Game game = GameLauncher.getInstance().load(file);
                startGame(game);
            } catch (Exception e) {
                showAlert("Erreur", "Impossible de charger la partie", e.getMessage());
            }
        }
    }

    private void startDefaultGame() {
        try {
            // Modification ici pour utiliser la méthode load() au lieu de loadDefault()
            Game game = GameLauncher.getInstance().load();
            startGame(game);
        } catch (Exception e) {
            showAlert("Erreur", "Impossible de démarrer la partie", e.getMessage());
        }
    }

    private void startGame(Game game) {
        if (currentGameEngine != null) {
            // Modification ici - supprimé l'appel à stop() si non disponible
            // currentGameEngine.stop();
        }

        currentGameEngine = new GameEngine(game, primaryStage.getScene());
        this.setCenter(currentGameEngine.getRoot());
        currentGameEngine.getRoot().requestFocus();
        currentGameEngine.start();

        primaryStage.sizeToScene();
        primaryStage.centerOnScreen();
    }

    private void openMapEditor() {
        Stage editorStage = new Stage();
        editorStage.setTitle("Éditeur de carte UBGarden");

        BorderPane editorRoot = new BorderPane();
        TextArea editorArea = new TextArea();
        Button saveBtn = new Button("Enregistrer");

        editorRoot.setCenter(editorArea);
        editorRoot.setBottom(saveBtn);

        editorStage.setScene(new Scene(editorRoot, 800, 600));
        editorStage.show();
    }

    private void showAlert(String title, String header, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }
}