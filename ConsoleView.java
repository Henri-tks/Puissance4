/**
 * Classe ConsoleView - Gère l'affichage dans la console avec couleurs
 */
public class ConsoleView {

    // === COULEURS ANSI (fonctionne sur la plupart des terminaux) ===
    private static final String RESET = "\u001B[0m";
    private static final String ROUGE = "\u001B[31m";
    private static final String JAUNE = "\u001B[33m";
    private static final String BLEU = "\u001B[34m";
    private static final String VERT = "\u001B[32m";
    private static final String CYAN = "\u001B[36m";

    /**
     * Affiche la grille de jeu avec couleurs
     */
    public void afficherGrille(Board board) {
        int[][] grille = board.getGrille();

        System.out.println();
        System.out.println(CYAN + "  0 1 2 3 4 5 6" + RESET);

        for (int[] ligne : grille) {
            System.out.print(BLEU + "| " + RESET);
            for (int cellule : ligne) {
                System.out.print(symbolePour(cellule) + " ");
            }
            System.out.println(BLEU + "|" + RESET);
        }

        System.out.println(BLEU + "-----------------" + RESET);
    }

    /**
     * Convertit un numéro de jeton en symbole coloré
     */
    private String symbolePour(int cellule) {
        if (cellule == 1) {
            return ROUGE + "X" + RESET;  // Joueur 1 en rouge
        } else if (cellule == 2) {
            return JAUNE + "O" + RESET;  // Joueur 2 en jaune
        } else {
            return ".";  // Case vide
        }
    }

    /**
     * Affiche un message simple
     */
    public void afficherMessage(String message) {
        System.out.println(message);
    }

    /**
     * Affiche un message de victoire (en vert)
     */
    public void afficherVictoire(String message) {
        System.out.println(VERT + message + RESET);
    }

    /**
     * Affiche un message d'erreur (en rouge)
     */
    public void afficherErreur(String message) {
        System.out.println(ROUGE + message + RESET);
    }

    /**
     * Affiche le titre du jeu
     */
    public void afficherTitre() {
        System.out.println();
        System.out.println(CYAN + "╔═══════════════════════╗" + RESET);
        System.out.println(CYAN + "║    " + JAUNE + "PUISSANCE 4" + CYAN + "        ║" + RESET);
        System.out.println(CYAN + "╚═══════════════════════╝" + RESET);
        System.out.println();
    }
}
