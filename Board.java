import java.util.Arrays;

public class Board {
    public static final int ROWS = 6;
    public static final int COLS = 7;
    public static final int EMPTY = 0;

    private int[][] grid;
    
    public Board() {
        grid = new int[ROWS][COLS];
        for (int[] row : grid) Arrays.fill(row, EMPTY);
    }

    public int[][] getGrid() { return grid; }

    // Place un jeton. Retourne true si réussi.
    public boolean dropToken(int col, int playerToken) {
        if (col < 0 || col >= COLS || grid[0][col] != EMPTY) return false;
        for (int r = ROWS - 1; r >= 0; r--) {
            if (grid[r][col] == EMPTY) {
                grid[r][col] = playerToken;
                return true;
            }
        }
        return false;
    }

    // RETIRE le dernier jeton d'une colonne (Pour le UNDO)
    public void removeToken(int col) {
        if (col < 0 || col >= COLS) return;
        for (int r = 0; r < ROWS; r++) {
            if (grid[r][col] != EMPTY) {
                grid[r][col] = EMPTY;
                return;
            }
        }
    }

    public boolean isFull() {
        for (int c = 0; c < COLS; c++) if (grid[0][c] == EMPTY) return false;
        return true;
    }

    // Vérifie la victoire (Algorithme complet)
    public boolean checkWin(int playerToken) {
        // Horizontal
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS - 3; c++) {
                if (grid[r][c] == playerToken && grid[r][c+1] == playerToken &&
                    grid[r][c+2] == playerToken && grid[r][c+3] == playerToken) return true;
            }
        }
        // Vertical
        for (int r = 0; r < ROWS - 3; r++) {
            for (int c = 0; c < COLS; c++) {
                if (grid[r][c] == playerToken && grid[r+1][c] == playerToken &&
                    grid[r+2][c] == playerToken && grid[r+3][c] == playerToken) return true;
            }
        }
        // Diagonale Ascendante (/)
        for (int r = 3; r < ROWS; r++) {
            for (int c = 0; c < COLS - 3; c++) {
                if (grid[r][c] == playerToken && grid[r-1][c+1] == playerToken &&
                    grid[r-2][c+2] == playerToken && grid[r-3][c+3] == playerToken) return true;
            }
        }
        // Diagonale Descendante (\)
        for (int r = 3; r < ROWS; r++) {
            for (int c = 3; c < COLS; c++) {
                if (grid[r][c] == playerToken && grid[r-1][c-1] == playerToken &&
                    grid[r-2][c-2] == playerToken && grid[r-3][c-3] == playerToken) return true;
            }
        }
        return false;
    }
}