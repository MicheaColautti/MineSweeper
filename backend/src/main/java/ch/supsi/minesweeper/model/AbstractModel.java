package ch.supsi.minesweeper.model;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
/**
 * Base astratta per tutti i model dell’applicazione.
 * Offre un meccanismo di osservazione tramite PropertyChangeSupport,
 * così da permettere alle view e ai controller di ricevere notifiche
 * su cambiamenti di stato.
 */
public abstract class AbstractModel {
    /**
     * Gestore standard Observer/Observable
     */
    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    /**
     * Registra un listener da notificare su ogni variazione di proprietà.
     *
     * @param listener listener da aggiungere
     */
    public void addPropertyChangeListener(PropertyChangeListener listener) {
        pcs.addPropertyChangeListener(listener);
    }
    /**
     * Rimuove un listener precedentemente registrato.
     *
     * @param listener listener da rimuovere
     */
    public void removePropertyChangeListener(PropertyChangeListener listener) {
        pcs.removePropertyChangeListener(listener);
    }
    /**
     * Notifica tutti i listener di un cambiamento.
     *
     * @param propertyName nome simbolico della proprietà modificata
     * @param oldValue     valore precedente
     * @param newValue     nuovo valore
     */
    protected void firePropertyChange(String propertyName,
                                      Object oldValue,
                                      Object newValue) {
        pcs.firePropertyChange(propertyName, oldValue, newValue);
    }
}
