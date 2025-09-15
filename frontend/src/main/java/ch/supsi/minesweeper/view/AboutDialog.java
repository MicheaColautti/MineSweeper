package ch.supsi.minesweeper.view;

import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Window;

public class AboutDialog extends Dialog<Void> {

    public AboutDialog(Window owner) {
        initOwner(owner);
        setTitle("About");
        setHeaderText(null);

        Text header = new Text("Minesweeper v1.0");
        header.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        VBox content = new VBox(10,
                header,
                new Text("Version: 1.0"),
                new Text("Build: 2025-05-12"),
                new Text("Developers:"),
                new Text("• Michea Colautti"),
                new Text("• Julian Cummaudo"),
                new Text("• Ambra Giuse Graziano")

        );
        getDialogPane().setContent(content);

        getDialogPane().getButtonTypes().add(ButtonType.OK);
    }
}