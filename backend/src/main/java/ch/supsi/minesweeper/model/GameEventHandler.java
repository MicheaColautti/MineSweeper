package ch.supsi.minesweeper.model;

import ch.supsi.minesweeper.controller.EventHandler;

public interface GameEventHandler extends EventHandler {

    /**
     * Avvia una nuova partita ripristinando il modello allo stato iniziale.
     */
    void newGame();

    /**
     * Salva lo stato corrente sul file attuale (overwrite).
     */
    void save();

    /**
     * Salva lo stato corrente in un percorso scelto dall'utente
     * (equivalente a “Save As…”).
     */
    void saveAs();

    /**
     * Carica una partita precedentemente salvata.
     */
    void open();

    /**
     * Imposta il numero di bombe da collocare sulla griglia
     * (richiede il riavvio della partita).
     */
    void setBombCount(int bombs);

    /**
     * Visualizza la finestra di preferenze dell’applicazione.
     */
    void preferences();

    /**
     * Mostra il dialogo “About”.
     */
    void about();

    /**
     * Mostra la guida / help.
     */
    void help();

    /**
     * Chiude in modo ordinato l’applicazione.
     */
    void quit();
}
