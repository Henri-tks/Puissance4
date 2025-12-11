public class ConsoleView {
    public void display(Board board) {
        int[][] grid = board.getGrid();
        System.out.println("\n  0 1 2 3 4 5 6"); // Numéros de colonnes
        for (int[] row : grid) {
            System.out.print("| ");
            for (int cell : row) {
                if (cell == 0) System.out.print(". ");
                else if (cell == 1) System.out.print("X "); // Joueur 1
                else System.out.print("O "); // Joueur 2
            }
            System.out.println("|");
        }
        System.out.println("-----------------");
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }
}