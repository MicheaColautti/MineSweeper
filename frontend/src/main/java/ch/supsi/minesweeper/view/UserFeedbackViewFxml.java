package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.i18n.LanguageManager;
import ch.supsi.minesweeper.i18n.Localizable;
import ch.supsi.minesweeper.model.AbstractModel;
import ch.supsi.minesweeper.model.GameModel;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.ScrollPane;
import javafx.scene.text.Text;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class UserFeedbackViewFxml implements UncontrolledFxView, Localizable {


    private static UserFeedbackViewFxml myself;

    private UserFeedbackViewFxml() {
    }

    public static UserFeedbackViewFxml getInstance() {
        if (myself == null) {
            myself = new UserFeedbackViewFxml();
            try {
                URL fxmlUrl = UserFeedbackViewFxml.class.getResource("/userfeedbackbar.fxml");
                if (fxmlUrl != null) {
                    FXMLLoader loader = new FXMLLoader(
                            fxmlUrl,
                            LanguageManager.getInstance().getBundle()   // bundle iniziale
                    );
                    loader.setController(myself);
                    loader.load();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return myself;
    }


    private GameModel gameModel;


    @FXML
    private ScrollPane containerPane;
    @FXML
    private Text userFeedbackBar;


    private ResourceBundle bundle;


    @Override
    public void initialize(AbstractModel model) {
        this.gameModel = (GameModel) model;
        LanguageManager.getInstance().register(this);
    }

    @Override
    public Node getNode() {
        return containerPane;
    }

    @Override
    public void update() {
        showMessage();
    }


    @Override
    public void updateTexts(ResourceBundle bundle) {
        this.bundle = bundle;
        showMessage();
    }

    private void showMessage() {
        if (bundle == null || gameModel == null) return;
        String msg;
        if (gameModel.isGameOver()) {
            msg = gameModel.isGameWon()
                    ? bundle.getString("label.win")
                    : bundle.getString("label.lost");
        } else {
            msg = bundle.getString("label.missingFlag") + " " + gameModel.getRemainingFlags();
        }
        Platform.runLater(() -> userFeedbackBar.setStyle("-fx-font-size: 16pt; -fx-font-weight: bold;"));
        Platform.runLater(() -> userFeedbackBar.setText(msg));
    }
}
