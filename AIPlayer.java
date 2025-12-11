import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AIPlayer implements Player {
    private String name;
    private int token;
    private int opponentToken;

    public AIPlayer(String name, int token, int opponentToken) {
        this.name = name;
        this.token = token;
        this.opponentToken = opponentToken;
    }

    @Override
    public int getMove(Board board) {
        System.out.println(name + " réfléchit...");
        try { Thread.sleep(1000); } catch (InterruptedException e) {} // Effet de "réflexion"

        // 1. Gagner immédiatement
        for (int c = 0; c < Board.COLS; c++) {
            if (canWin(board, c, token)) return c;
        }

        // 2. Bloquer l'adversaire
        for (int c = 0; c < Board.COLS; c++) {
            if (canWin(board, c, opponentToken)) {
                System.out.println(name + " voit que vous allez gagner et bloque !");
                return c;
            }
        }

        // 3. Sinon, aléatoire valide
        List<Integer> validCols = new ArrayList<>();
        for (int c = 0; c < Board.COLS; c++) {
            if (board.getGrid()[0][c] == Board.EMPTY) validCols.add(c);
        }
        return validCols.get(new Random().nextInt(validCols.size()));
    }

    private boolean canWin(Board board, int col, int pToken) {
        if (board.getGrid()[0][col] != Board.EMPTY) return false;
        board.dropToken(col, pToken); 
        boolean win = board.checkWin(pToken);
        board.removeToken(col);       
        return win;
    }

    @Override
    public int getToken() { return token; }
    @Override
    public String getName() { return name; }
}