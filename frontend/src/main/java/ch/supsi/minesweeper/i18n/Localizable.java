package ch.supsi.minesweeper.i18n;

import java.util.ResourceBundle;

public interface Localizable {
    /**
     * Chiamato ogni volta che cambia la lingua.
     */
    void updateTexts(ResourceBundle bundle);
}
