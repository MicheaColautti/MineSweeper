package ch.supsi.minesweeper.model;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Path;
import java.util.Random;

/**
 * Implementa le interfacce GameEventHandler e PlayerEventHandler.
 * Basato sulla consegna, gestisce:
 * - Inizializzazione di una griglia 9x9 con numero personalizzabile di bombe.
 * - Logica di svelamento delle celle (move) e flood fill.
 * - Salvataggio dello stato attuale del gioco in un file.
 */
public class GameModel extends AbstractModel implements GameEventHandler, PlayerEventHandler {

    private static final int SIZE = 9;
    private static GameModel instance;
    private int bombCount = 10; // Valore di default, modificabile dall'utente
    private Cell[][] board;
    private boolean gameOver;
    private boolean gameWon;
    private Path lastSavePath = null;
    private int lastSelectedRow = -1;
    private int lastSelectedCol = -1;


    public int getBombCount() {
        return bombCount;
    }

    // Costruttore privato per il pattern Singleton
    private GameModel() {
        newGame();
    }

    // Metodo per ottenere l'istanza unica di GameModel
    public static GameModel getInstance() {
        if (instance == null) {
            instance = new GameModel();
        }
        return instance;
    }

    /**
     * Avvia una nuova partita: inizializza la griglia, posiziona le bombe e calcola
     * per ogni cella il numero di bombe adiacenti.
     */
    @Override
    public void newGame() {
        gameOver = false;
        gameWon = false;
        board = new Cell[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = new Cell();
            }
        }
        placeBombs();
        calculateAdjacentBombs();
    }

    // Posiziona casualmente le bombe nella griglia evitando duplicazioni.
    private void placeBombs() {
        Random rand = new Random();
        int placedBombs = 0;
        while (placedBombs < bombCount) {
            int r = rand.nextInt(SIZE);
            int c = rand.nextInt(SIZE);
            if (!board[r][c].bomb) {
                board[r][c].bomb = true;
                placedBombs++;
            }
        }
    }

    // Per ogni cella calcola il numero di bombe presenti nelle celle adiacenti.
    private void calculateAdjacentBombs() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j].adjacentBombs = countAdjacentBombs(i, j);
            }
        }
    }

    // Conta le bombe nelle celle adiacenti a quella in posizione (row, col).
    private int countAdjacentBombs(int row, int col) {
        int count = 0;
        for (int i = row - 1; i <= row + 1; i++) {
            for (int j = col - 1; j <= col + 1; j++) {
                if (i >= 0 && i < SIZE && j >= 0 && j < SIZE && !(i == row && j == col)) {
                    if (board[i][j].bomb) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Metodo legacy, mantiene la compatibilità con codice esistente.
     * Chiama openCell sulla cella precedentemente impostata con setSelectedCell.
     */
    @Override
    @Deprecated
    public void move() {
        if (lastSelectedRow >= 0 && lastSelectedCol >= 0) {
            openCell(lastSelectedRow, lastSelectedCol);
        }
    }

    @Override
    public void openCell(int row, int col) {
        if (gameOver || board[row][col].flagged) return;
        revealCell(row, col);
        checkWinCondition();
        firePropertyChange("cellOpened", null, new int[]{row, col});
    }

    @Override
    public void toggleFlag(int row, int col) {
        if (gameOver || board[row][col].revealed) return;
        board[row][col].flagged = !board[row][col].flagged;
        firePropertyChange("cellFlagToggled", null, new int[]{row, col});
    }

    @Override
    public void chord(int row, int col) {
        if (gameOver || !board[row][col].revealed) return;

        int surroundingFlags = 0;
        for (int i = row - 1; i <= row + 1; i++) {
            for (int j = col - 1; j <= col + 1; j++) {
                if (i >= 0 && i < SIZE && j >= 0 && j < SIZE && !(i == row && j == col)) {
                    if (board[i][j].flagged) surroundingFlags++;
                }
            }
        }
        if (surroundingFlags == board[row][col].adjacentBombs) {
            for (int i = row - 1; i <= row + 1; i++) {
                for (int j = col - 1; j <= col + 1; j++) {
                    if (i >= 0 && i < SIZE && j >= 0 && j < SIZE && !(i == row && j == col)) {
                        openCell(i, j);
                    }
                }
            }
        }
    }

    @Override
    public void saveAs() {
        save();
    }

    @Override                    // resta il metodo “no-arg”
    public void open() {
        if (lastSavePath == null) {
            throw new IllegalStateException(
                    "Percorso di caricamento non impostato: scegli un file con Open…");
        }
        open(lastSavePath);      // delega all’overload
    }

    /**
     * Carica dal file indicato e aggiorna lastSavePath.
     */
    public void open(Path path) {
        this.lastSavePath = path;

        int[] meta = new int[3];
        board = GamePersistence.load(path, SIZE, meta);   // riusa la utility 
        bombCount = meta[0];
        gameOver = meta[1] == 1;
        gameWon = meta[2] == 1;

        firePropertyChange("gameLoaded", null, null);
    }

    @Override
    public void setBombCount(int bombs) {
        if (bombs > 0 && bombs < SIZE * SIZE) {
            this.bombCount = bombs;
            newGame();
            firePropertyChange("bombCountChanged", null, bombs);
        }
    }

    // The following methods are currently UI-driven and therefore do nothing at model level.
    @Override
    public void preferences() {
    }

    @Override
    public void about() {
    }

    @Override
    public void help() {
    }

    @Override
    public void quit() {
    }

    /**
     * Imposta il percorso del file di salvataggio scelto dall'utente.
     */
    public void setLastSavePath(java.nio.file.Path p) {
        this.lastSavePath = p;
    }

    /**
     * Salva lo stato attuale della partita in un file di testo.
     * Il file contiene il numero di bombe, lo stato di gioco (gameOver e gameWon)
     * e la rappresentazione della griglia (ogni cella viene salvata come:
     * "B" per bomba, "N" per nessuna bomba, seguita da "R" (rivelata) o "U" (non rivelata) e dal numero di bombe adiacenti).
     */
    @Override
    public void save() {
        if (lastSavePath == null) {
            throw new IllegalStateException(
                    "Percorso di salvataggio non impostato: usa Save As la prima volta.");
        }
        GamePersistence.save(board, bombCount, gameOver, gameWon, lastSavePath);
    }

    public void save(Path newPath) {
        this.lastSavePath = newPath;
        GamePersistence.save(board, bombCount, gameOver, gameWon, newPath);
    }

    // Metodo ricorsivo per rivelare la cella e, se non ci sono bombe adiacenti, le celle circostanti.
    private void revealCell(int row, int col) {
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE || board[row][col].revealed) {
            return;
        }


        board[row][col].flagged = false;
        board[row][col].revealed = true;
        // Se la cella contiene una bomba, la partita termina.
        if (board[row][col].bomb) {
            gameOver = true;
            System.out.println("BOOM! Game Over.");
            return;
        }
        // Se non vi sono bombe adiacenti, si continua la flood fill sulle celle vicine.
        if (board[row][col].adjacentBombs == 0) {
            for (int i = row - 1; i <= row + 1; i++) {
                for (int j = col - 1; j <= col + 1; j++) {
                    if (!(i == row && j == col)) {
                        revealCell(i, j);
                    }
                }
            }
        }
    }

    // Verifica se il giocatore ha vinto, controllando che tutte le celle non contenenti bombe siano state rivelate.
    private void checkWinCondition() {
        int unrevealedCount = 0;
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (!board[i][j].revealed) {
                    unrevealedCount++;
                }
            }
        }
        if (unrevealedCount == bombCount) {
            gameWon = true;
            gameOver = true;
            System.out.println("Congratulations! You've won the game!");
        }
    }

    // I metodi getter per le informazioni sullo stato della cella e del gioco
    public boolean isCellRevealed(int row, int col) {
        return board[row][col].isRevealed();
    }

    public boolean isCellBomb(int row, int col) {
        return board[row][col].isBomb();
    }

    public int getCellAdjacentBombs(int row, int col) {
        return board[row][col].getAdjacentBombs();
    }

    public boolean isCellFlagged(int row, int col) {
        return board[row][col].isFlagged();
    }

    public boolean isGameOver() {
        return gameOver;
    }

    /**
     * True solo se il giocatore ha vinto.
     */
    public boolean isGameWon() {
        return gameWon;
    }

    /**
     * Numero di bandiere ancora disponibili.
     */
    public int getRemainingFlags() {
        int placed = 0;
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (board[r][c].flagged) placed++;
            }
        }
        return bombCount - placed;
    }

}