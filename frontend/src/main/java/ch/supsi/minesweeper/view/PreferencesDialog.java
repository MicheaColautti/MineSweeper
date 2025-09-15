package ch.supsi.minesweeper.view;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Window;

/**
 * Dialog delle preferenze.
 * - Bomb Count: campo numerico con validazione.
 * - Language: ComboBox (impalcatura, da collegare in futuro).
 */
public class PreferencesDialog extends Dialog<PreferencesDialog.Result> {

    /**
     * Valori scelti dall’utente.
     */
    public static final class Result {
        public final int bombCount;
        public final String language;   // es. "English", "Italiano"…

        private Result(int bombCount, String language) {
            this.bombCount = bombCount;
            this.language = language;
        }
    }

    public PreferencesDialog(Window owner, int currentBombs) {
        setTitle("Preferences");
        initOwner(owner);

        ButtonType ok = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        getDialogPane().getButtonTypes().addAll(ok, ButtonType.CANCEL);

        TextField bombsField = new TextField(String.valueOf(currentBombs));
        bombsField.setPromptText("1-80");

        ComboBox<String> langBox = new ComboBox<>();
        langBox.getItems().addAll("System default", "English", "Italiano", "Deutsch");
        langBox.getSelectionModel().selectFirst();

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.addRow(0, new Label("Bombs:"), bombsField);
        grid.addRow(1, new Label("Language:"), langBox);
        getDialogPane().setContent(grid);

        setResultConverter(btn -> {
            if (btn != ok) return null;
            try {
                int bombs = Integer.parseInt(bombsField.getText().trim());
                return new Result(bombs, langBox.getValue());
            } catch (NumberFormatException ex) {
                new Alert(Alert.AlertType.ERROR,
                        "Please enter a valid integer for the bomb count.")
                        .showAndWait();
                return null;            // dialog remains open
            }
        });
    }


}
