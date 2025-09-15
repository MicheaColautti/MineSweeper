package ch.supsi.minesweeper.i18n;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.Locale;
import java.util.ResourceBundle;

public class LanguageManager {

    private static final LanguageManager INSTANCE = new LanguageManager();

    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    private Locale locale;
    private ResourceBundle bundle;

    private LanguageManager() {
        // default - usa l’OS o ripiega su en_US
        setLocale(Locale.getDefault());
    }

    public static LanguageManager getInstance() {
        return INSTANCE;
    }

    /* -- API pubblica -- */
    public void setLocale(Locale newLocale) {
        if (newLocale.equals(locale)) return;          // già attiva
        locale = newLocale;
        bundle = ResourceBundle.getBundle("lang", locale);
        pcs.firePropertyChange("bundle", null, bundle); // notifica immediata
    }

    public Locale getLocale() {
        return locale;
    }

    public ResourceBundle getBundle() {
        return bundle;
    }

    public String getString(String key) {
        return bundle.getString(key);
    }

    /* listener */
    public void register(Localizable l) {
        // 1) invia subito i testi correnti
        l.updateTexts(bundle);
        // 2) aggiorna a ogni cambio lingua
        pcs.addPropertyChangeListener(
                (evt) -> l.updateTexts((ResourceBundle) evt.getNewValue()));
    }
}
