package ch.supsi.minesweeper;

import ch.supsi.minesweeper.controller.GameController;
import ch.supsi.minesweeper.i18n.LanguageManager;
import ch.supsi.minesweeper.model.AbstractModel;
import ch.supsi.minesweeper.model.GameEventHandler;
import ch.supsi.minesweeper.model.GameModel;
import ch.supsi.minesweeper.model.PlayerEventHandler;
import ch.supsi.minesweeper.view.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class MainFx extends Application {

    public static final String APP_TITLE = "mine sweeper";

    private final GameModel gameModel;
    private final ControlledFxView menuBarView;
    private final ControlledFxView gameBoardView;
    private final UncontrolledFxView userFeedbackView;
    private final GameEventHandler gameEventHandler;
    private final PlayerEventHandler playerEventHandler;

    private ResourceBundle bundle;
    private Locale locale;


    public MainFx() {
        // GAME MODEL
        this.gameModel = GameModel.getInstance();

        locale = LanguageManager.getInstance().getLocale();
        bundle = LanguageManager.getInstance().getBundle();

        // VIEWS
        this.menuBarView = MenuBarViewFxml.getInstance();
        this.gameBoardView = GameBoardViewFxml.getInstance();
        this.userFeedbackView = UserFeedbackViewFxml.getInstance();

        // CONTROLLERS
        this.gameEventHandler = GameController.getInstance();
        this.playerEventHandler = GameController.getInstance();

        // SCAFFOLDING of M-V-C
        this.menuBarView.initialize(this.gameEventHandler, this.gameModel);
        this.gameBoardView.initialize(this.playerEventHandler, this.gameModel);
        this.userFeedbackView.initialize(this.gameModel);
        GameController.getInstance().initialize(List.of(this.menuBarView, this.gameBoardView, this.userFeedbackView));
    }

    @Override
    public void start(Stage primaryStage) {
        // handle the main window close request
        // in real life, this event should not be dealt with here!
        // it should actually be delegated to a suitable ExitController!

        primaryStage.setOnCloseRequest(event -> {
            locale = LanguageManager.getInstance().getLocale();
            bundle = LanguageManager.getInstance().getBundle();
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setTitle(bundle.getString("confirmation.title"));
            confirm.setHeaderText(bundle.getString("confirmation.exitMessage"));

            // Show the dialog and wait for the response
            ButtonType result = confirm.showAndWait().orElse(ButtonType.CANCEL);
            if (result != ButtonType.OK) {
                event.consume(); // prevent the window from closing
            }
        });


        // SCAFFOLDING OF MAIN PANE
        BorderPane mainBorderPane = new BorderPane();
        mainBorderPane.setTop(this.menuBarView.getNode());
        mainBorderPane.setCenter(this.gameBoardView.getNode());
        mainBorderPane.setBottom(this.userFeedbackView.getNode());

        // SCENE
        Scene scene = new Scene(mainBorderPane);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        // PRIMARY STAGE
        primaryStage.setTitle(APP_TITLE);
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.toFront();
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
