package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.controller.EventHandler;
import ch.supsi.minesweeper.model.AbstractModel;
import ch.supsi.minesweeper.model.GameModel;
import ch.supsi.minesweeper.model.PlayerEventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;

import java.io.IOException;
import java.net.URL;

public class GameBoardViewFxml implements ControlledFxView {

    private static GameBoardViewFxml myself;

    private PlayerEventHandler playerEventHandler;
    private GameModel gameModel;

    @FXML
    private GridPane containerPane;

    private GameBoardViewFxml() {
    }

    /* ---------- Singleton ---------- */
    public static GameBoardViewFxml getInstance() {
        if (myself == null) {
            myself = new GameBoardViewFxml();
            try {
                URL fxmlUrl = GameBoardViewFxml.class.getResource("/gameboard.fxml");
                if (fxmlUrl != null) {
                    FXMLLoader loader = new FXMLLoader(fxmlUrl);
                    loader.setController(myself);
                    loader.load();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return myself;
    }

    /* ---------- ControlledFxView ---------- */
    @Override
    public void initialize(EventHandler eventHandler, AbstractModel model) {
        this.playerEventHandler = (PlayerEventHandler) eventHandler;
        this.gameModel = (GameModel) model;
        attachBehaviour();
    }

    /**
     * Collega i mouse-handler a ciascun bottone della griglia.
     * Left → openCell, Right → toggleFlag, Middle → chord.
     */
    private void attachBehaviour() {
        for (Node node : containerPane.getChildren()) {
            if (node instanceof Button btn) {
                int row = GridPane.getRowIndex(btn) == null ? 0 : GridPane.getRowIndex(btn);
                int col = GridPane.getColumnIndex(btn) == null ? 0 : GridPane.getColumnIndex(btn);

                // stile iniziale
                btn.getStyleClass().add("covered");

                btn.setOnMouseClicked(e -> {
                    if (e.getButton() == MouseButton.PRIMARY) {
                        playerEventHandler.openCell(row, col);
                    } else if (e.getButton() == MouseButton.SECONDARY) {
                        playerEventHandler.toggleFlag(row, col);
                    } else if (e.getButton() == MouseButton.MIDDLE) {
                        playerEventHandler.chord(row, col);
                    }
                });
            }
        }
    }

    @Override
    public Node getNode() {
        return containerPane;
    }

    /* ---------- DataView ---------- */
    @Override
    public void update() {
        for (Node node : containerPane.getChildren()) {
            if (node instanceof Button btn) {
                // reset classi
                btn.getStyleClass().removeAll("covered", "revealed", "flagged");

                int row = GridPane.getRowIndex(btn) == null ? 0 : GridPane.getRowIndex(btn);
                int col = GridPane.getColumnIndex(btn) == null ? 0 : GridPane.getColumnIndex(btn);

                if (gameModel.isCellRevealed(row, col)) {
                    // cella scoperta
                    if (gameModel.isCellBomb(row, col)) {
                        btn.setText("B");
                    } else {
                        int around = gameModel.getCellAdjacentBombs(row, col);
                        btn.setText(around == 0 ? "" : String.valueOf(around));
                    }
                    btn.getStyleClass().add("revealed");
                } else {
                    // cella coperta
                    if (gameModel.isCellFlagged(row, col)) {
                        btn.setText("⚑");
                        btn.getStyleClass().add("flagged");
                    } else {
                        btn.setText("");
                        btn.getStyleClass().add("covered");
                    }
                }
            }
        }
    }
}