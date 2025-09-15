package ch.supsi.minesweeper.model;

import java.io.*;
import java.nio.file.*;

public class GamePersistence {

    /**
     * Salva lo stato della partita.
     * <p>Formato di ogni cella:</p>
     * <ul>
     *   <li>0 → "B" (bomba) o "N" (non bomba)</li>
     *   <li>1 → "R" (rivelata) o "U" (coperta)</li>
     *   <li>2 → "F" (flag) o "C" (clear / nessuna flag)</li>
     *   <li>dal 3 in poi → numero di bombe adiacenti (può avere due cifre)</li>
     * </ul>
     */
    public static void save(Cell[][] board, int bombCount, boolean gameOver, boolean gameWon, Path path) {
        try (PrintWriter out = new PrintWriter(new FileWriter(path.toFile()))) {
            out.println(bombCount);
            out.println(gameOver);
            out.println(gameWon);
            for (Cell[] row : board) {
                for (Cell cell : row) {
                    out.print(
                            (cell.bomb ? "B" : "N") +
                                    (cell.revealed ? "R" : "U") +
                                    (cell.flagged ? "F" : "C") +
                                    cell.adjacentBombs + " "
                    );
                }
                out.println();
            }
            System.out.println("Game saved successfully!");
        } catch (IOException e) {
            System.err.println("Error saving game: " + e.getMessage());
        }
    }

    /**
     * Carica lo stato della partita.
     * <p>Supporta sia il nuovo formato (con flag) sia quello legacy a 3 caratteri.</p>
     *
     * @param meta array di dimensione 3 dove verranno scritti: bombCount, gameOver (1/0), gameWon (1/0)
     */
    public static Cell[][] load(Path path, int size, int[] meta) {
        Cell[][] board = new Cell[size][size];
        try (BufferedReader br = Files.newBufferedReader(path)) {
            meta[0] = Integer.parseInt(br.readLine()); // bombCount
            meta[1] = Boolean.parseBoolean(br.readLine()) ? 1 : 0; // gameOver
            meta[2] = Boolean.parseBoolean(br.readLine()) ? 1 : 0; // gameWon

            for (int i = 0; i < size; i++) {
                String[] tokens = br.readLine().trim().split("\\s+");
                for (int j = 0; j < size; j++) {
                    String t = tokens[j];
                    Cell cell = new Cell();
                    cell.bomb = t.charAt(0) == 'B';
                    cell.revealed = t.charAt(1) == 'R';

                    if (t.length() == 3) {          // formato legacy (senza flag)
                        cell.flagged = false;
                        cell.adjacentBombs = Character.getNumericValue(t.charAt(2));
                    } else {                        // nuovo formato
                        cell.flagged = t.charAt(2) == 'F';
                        cell.adjacentBombs = Integer.parseInt(t.substring(3));
                    }
                    board[i][j] = cell;
                }
            }
            System.out.println("Game loaded successfully!");
        } catch (IOException e) {
            System.err.println("Error loading game: " + e.getMessage());
        }
        return board;
    }
}
