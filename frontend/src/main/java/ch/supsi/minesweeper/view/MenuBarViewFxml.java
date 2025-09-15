package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.controller.EventHandler;
import ch.supsi.minesweeper.i18n.LanguageManager;
import ch.supsi.minesweeper.i18n.Localizable;
import ch.supsi.minesweeper.model.AbstractModel;
import ch.supsi.minesweeper.model.GameEventHandler;
import ch.supsi.minesweeper.model.GameModel;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class MenuBarViewFxml implements ControlledFxView, Localizable {

    /* ---------- Singleton ---------- */

    private static MenuBarViewFxml myself;

    public MenuBarViewFxml() {
    }

    public static MenuBarViewFxml getInstance() {
        if (myself == null) {
            myself = new MenuBarViewFxml();
            try {
                URL fxmlUrl = MenuBarViewFxml.class.getResource("/menubar.fxml");
                if (fxmlUrl != null) {
                    FXMLLoader loader = new FXMLLoader(fxmlUrl,
                            LanguageManager.getInstance().getBundle()); // bundle iniziale
                    loader.load();
                    myself = loader.getController();

                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return myself;
    }

    /* ---------- Riferimenti MVC ---------- */

    private GameEventHandler gameEventHandler;
    private GameModel gameModel;

    /* ---------- FXML ---------- */

    @FXML
    private MenuBar menuBar;

    @FXML
    private Menu fileMenu;
    @FXML
    private Menu editMenu;
    @FXML
    private Menu helpMenu;

    @FXML
    private MenuItem newMenuItem;
    @FXML
    private MenuItem openMenuItem;
    @FXML
    private MenuItem saveMenuItem;
    @FXML
    private MenuItem saveAsMenuItem;
    @FXML
    private MenuItem quitMenuItem;
    @FXML
    private MenuItem preferencesMenuItem;
    @FXML
    private MenuItem aboutMenuItem;
    @FXML
    private MenuItem helpMenuItem;

    /* ---------- ControlledFxView ---------- */

    @Override
    public void initialize(EventHandler eh, AbstractModel m) {
        createBehaviour();
        this.gameEventHandler = (GameEventHandler) eh;
        this.gameModel = (GameModel) m;

        // Si registra per ricevere gli update linguistici
        LanguageManager.getInstance().register(this);
    }

    @Override
    public Node getNode() {
        return menuBar;
    }

    @Override
    public void update() {
        // hook da chiamare dal modello se necessario
    }

    /* ---------- Localizable ---------- */

    @Override
    public void updateTexts(ResourceBundle bundle) {
        fileMenu.setText(bundle.getString("menu.file"));
        editMenu.setText(bundle.getString("menu.edit"));
        helpMenu.setText(bundle.getString("menu.help"));

        newMenuItem.setText(bundle.getString("menu.file.new"));
        openMenuItem.setText(bundle.getString("menu.file.open"));
        saveMenuItem.setText(bundle.getString("menu.file.save"));
        saveAsMenuItem.setText(bundle.getString("menu.file.saveAs"));
        quitMenuItem.setText(bundle.getString("menu.file.quit"));

        preferencesMenuItem.setText(bundle.getString("menu.edit.preferences"));

        aboutMenuItem.setText(bundle.getString("menu.help.about"));
        helpMenuItem.setText(bundle.getString("menu.help.help"));
    }

    /* ---------- Behaviour ---------- */

    private void createBehaviour() {
        // --- FILE ---
        newMenuItem.setOnAction(e -> gameEventHandler.newGame());
        openMenuItem.setOnAction(e -> gameEventHandler.open());
        saveMenuItem.setOnAction(e -> gameEventHandler.save());
        saveAsMenuItem.setOnAction(e -> gameEventHandler.saveAs());
        quitMenuItem.setOnAction(e -> gameEventHandler.quit());

        // --- EDIT ---
        preferencesMenuItem.setOnAction(e -> gameEventHandler.preferences());

        // --- HELP ---
        aboutMenuItem.setOnAction(e -> gameEventHandler.about());
        helpMenuItem.setOnAction(e -> gameEventHandler.help());
    }
}
