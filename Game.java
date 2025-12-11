import java.util.Stack;

public class Game {
    private Board board;
    private ConsoleView view;
    private Player p1, p2;
    private Stack<Integer> history; // Stocke les colonnes jouées

    public Game(Player p1, Player p2) {
        this.board = new Board();
        this.view = new ConsoleView();
        this.p1 = p1;
        this.p2 = p2;
        this.history = new Stack<>();
    }

    public void start() {
        Player current = p1;
        view.showMessage("=== PUISSANCE 4 ===");
        
        while (true) {
            view.display(board);
            
            // Gestion du tour
            int col = current.getMove(board);

            // GESTION DU UNDO (Retour en arrière)
            if (col == -1) {
                if (history.isEmpty()) {
                    view.showMessage("Impossible de revenir en arrière !");
                    continue;
                }
                // On annule le dernier coup
                int lastCol = history.pop();
                board.removeToken(lastCol);
                view.showMessage("Retour en arrière effectué.");
                // On change de joueur pour revenir au précédent
                current = (current == p1) ? p2 : p1;
                continue;
            }

            // Coup Normal
            if (board.dropToken(col, current.getToken())) {
                history.push(col); // Ajout à l'historique

                if (board.checkWin(current.getToken())) {
                    view.display(board);
                    view.showMessage("VICTOIRE de " + current.getName() + " !");
                    break;
                }
                if (board.isFull()) {
                    view.display(board);
                    view.showMessage("Match Nul !");
                    break;
                }
                current = (current == p1) ? p2 : p1; // Changement de joueur
            } else {
                view.showMessage("Coup invalide, réessayez.");
            }
        }
    }
}