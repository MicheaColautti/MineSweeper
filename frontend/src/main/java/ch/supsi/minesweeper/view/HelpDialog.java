package ch.supsi.minesweeper.view;

import ch.supsi.minesweeper.i18n.LanguageManager;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Window;

import java.io.InputStream;
import java.util.Locale;
import java.util.ResourceBundle;

public class HelpDialog extends Dialog<Void> {
    private ResourceBundle bundle;
    private Locale locale;

    public HelpDialog(Window owner) {
        initOwner(owner);
        locale = LanguageManager.getInstance().getLocale();
        bundle = LanguageManager.getInstance().getBundle();

        setTitle(bundle.getString("help.title"));
        setHeaderText(null);

        Text header = new Text(bundle.getString("help.header"));
        header.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Text instructions = new Text(bundle.getString("help.instructions"));
        Text click = new Text(bundle.getString("help.click"));
        Text flag = new Text(bundle.getString("help.flag"));

        Text lingua = new Text(bundle.getString("help.lingua"));
        String langCode = locale.getLanguage();
        ImageView clickImage = null;
        InputStream clickStream = getClass().getResourceAsStream("/images/right-click.png");
        if (clickStream == null) {
            System.err.println("Immagine right-click.png non trovata!");
        } else {
            clickImage = new ImageView(new Image(clickStream));
            clickImage.setFitWidth(200);
            clickImage.setPreserveRatio(true);
        }

        ImageView flagImage = null;
        InputStream flagStream = getClass().getResourceAsStream("/images/flag.png");
        if (flagStream == null) {
            System.err.println("Immagine flag.png non trovata!");
        } else {
            flagImage = new ImageView(new Image(flagStream));
            flagImage.setFitWidth(200);
            flagImage.setPreserveRatio(true);
        }

        VBox content = new VBox(10,
                header,
                instructions,
                click,
                new Text(bundle.getString("help.click")),
                clickImage != null ? clickImage : new Text("[immagine click mancante]"),
                flag,
                new Text(bundle.getString("help.flag")),
                flagImage != null ? flagImage : new Text("[immagine flag mancante]"),
                lingua

        );
        content.setStyle("-fx-padding: 10");
        getDialogPane().setContent(content);

        getDialogPane().getButtonTypes().add(ButtonType.OK);
    }
}
