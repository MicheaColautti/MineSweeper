package ch.supsi.minesweeper.controller;

import ch.supsi.minesweeper.i18n.LanguageManager;
import ch.supsi.minesweeper.model.*;
import ch.supsi.minesweeper.view.AboutDialog;
import ch.supsi.minesweeper.view.DataView;
import ch.supsi.minesweeper.view.HelpDialog;
import ch.supsi.minesweeper.view.PreferencesDialog;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.FileChooser;

import java.io.File;
import java.nio.file.Path;
import java.util.List;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.Locale;
import java.util.Optional;
import java.util.ResourceBundle;


public class GameController implements PropertyChangeListener, GameEventHandler, PlayerEventHandler {

    private static GameController myself;
    private GameModel gameModel;
    private List<DataView> views;
    private int currentSize = 9;
    private int currentBombs = 10;
    private Path lastSavePath;

    private ResourceBundle bundle;

    private GameController() {
        setDefaultLanguage();
        startNewGame();
    }


    public static GameController getInstance() {
        if (myself == null) {
            myself = new GameController();
        }
        return myself;
    }


    public void initialize(List<DataView> views) {
        this.views = views;
    }

    @Override
    public void newGame() {
        startNewGame();
        System.out.println(bundle.getString("message.newGame"));
        updateViews();
    }


    private void startNewGame() {
        gameModel = GameModel.getInstance();
        gameModel.setBombCount(currentBombs);
        gameModel.newGame();
        gameModel.addPropertyChangeListener(this);
    }

    @Override
    public void save() {
        if (lastSavePath == null) {
            saveAs();
        } else {
            gameModel.save();
            System.out.println(bundle.getString("message.gameSaved"));
        }
    }

    @Override
    public void saveAs() {
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Minesweeper save (*.msw)", "*.msw"));
        File f = fc.showSaveDialog(null);

        if (f != null) {
            lastSavePath = f.toPath();
            gameModel.save(lastSavePath);
            System.out.println(bundle.getString("message.gameSavedAs"));
        }
    }

    @Override
    public void open() {
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Minesweeper save (*.msw)", "*.msw"));
        File f = fc.showOpenDialog(null);

        if (f != null) {
            lastSavePath = f.toPath();
            gameModel.open(lastSavePath);
            updateViews();
        }
    }

    @Override
    public void setBombCount(int bombs) {
        this.currentBombs = bombs;
        System.out.println("Bomb count set to: " + bombs);
    }

    @Override
    public void preferences() {
        PreferencesDialog dlg = new PreferencesDialog(null, gameModel.getBombCount());

        dlg.showAndWait().ifPresent(result -> {
            gameModel.setBombCount(result.bombCount);

            System.out.println("Selected language from dialog: " + result.language);

            Locale locale =
                    switch (result.language) {
                        case "Italiano" -> Locale.ITALIAN;
                        case "Deutsch" -> Locale.GERMAN;
                        case "English" -> Locale.ENGLISH;
                        default -> Locale.getDefault();
                    };
            LanguageManager.getInstance().setLocale(locale);

            System.out.println("Locale to be set: " + locale);

        });
    }


    @Override
    public void about() {
        AboutDialog dlg = new AboutDialog(null);
        dlg.showAndWait();
    }

    @Override
    public void help() {
        HelpDialog dlg = new HelpDialog(null);
        dlg.showAndWait();
    }

    @Override
    public void quit() {
        bundle = LanguageManager.getInstance().getBundle();

        System.out.println(bundle.getString("message.quitRequested"));

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(bundle.getString("confirmation.title")); // ad esempio "Conferma uscita"
        alert.setHeaderText(null);
        alert.setContentText(bundle.getString("confirmation.exitMessage")); // es. "Sei sicuro di voler uscire?"

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            System.exit(0);
        }
        // se l’utente preme CANCEL o chiude il dialogo, non fa nulla
    }


    @Override
    public void openCell(int row, int col) {
        gameModel.openCell(row, col);
        updateViews();
    }

    @Override
    public void toggleFlag(int row, int col) {
        gameModel.toggleFlag(row, col);
        updateViews();
    }

    @Override
    public void chord(int row, int col) {
        System.out.println("Chord requested.");
        gameModel.chord(row, col);
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        updateViews();
    }


    private void updateViews() {
        if (views != null) {
            views.forEach(DataView::update);
        }
    }

    @Override
    public void move() {

    }

    private void setDefaultLanguage() {
        bundle = ResourceBundle.getBundle("lang", Locale.ITALY);
    }

}


