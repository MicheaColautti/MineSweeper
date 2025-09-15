package ch.supsi.minesweeper.model;

import ch.supsi.minesweeper.controller.EventHandler;

public interface PlayerEventHandler extends EventHandler {

    /**
     * Clic sinistro: apre (rivela) la cella indicata.
     *
     * @param row riga della cella
     * @param col colonna della cella
     */
    void openCell(int row, int col);

    /**
     * Clic destro: piazza o rimuove una bandierina sulla cella.
     *
     * @param row riga della cella
     * @param col colonna della cella
     */
    void toggleFlag(int row, int col);

    /**
     * “Chord” (doppio‑click su una cella già rivelata) per aprire
     * tutte le celle adiacenti se il numero di bandierine coincide
     * con il numero di mine circostanti.
     *
     * @param row riga della cella
     * @param col colonna della cella
     */
    void chord(int row, int col);

    /**
     * Metodo legacy: usato dai prototipi iniziali.
     * Sarà rimosso quando le view utilizzeranno i metodi specifici.
     */
    @Deprecated
    void move();
}
