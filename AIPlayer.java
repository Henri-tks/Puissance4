import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Classe AIPlayer - Intelligence artificielle simple
 * Stratégie : 1) Gagner si possible, 2) Bloquer l'adversaire, 3) Jouer au hasard
 */
public class AIPlayer implements Player {

    // === ATTRIBUTS ===
    private String nom;
    private int jeton;
    private int jetonAdversaire;
    private Random random;

    // === CONSTRUCTEUR ===
    public AIPlayer(String nom, int jeton, int jetonAdversaire) {
        this.nom = nom;
        this.jeton = jeton;
        this.jetonAdversaire = jetonAdversaire;
        this.random = new Random();
    }

    // === MÉTHODES ===

    @Override
    public int choisirColonne(Board board) {
        System.out.println(nom + " réfléchit...");
        pause(800); // Petit délai pour l'effet

        // Étape 1 : Chercher un coup gagnant
        int coupGagnant = trouverCoupGagnant(board, jeton);
        if (coupGagnant != -1) {
            System.out.println(nom + " va gagner !");
            return coupGagnant;
        }

        // Étape 2 : Bloquer l'adversaire s'il peut gagner
        int coupABloquer = trouverCoupGagnant(board, jetonAdversaire);
        if (coupABloquer != -1) {
            System.out.println(nom + " bloque votre victoire !");
            return coupABloquer;
        }

        // Étape 3 : Jouer au hasard parmi les colonnes valides
        return choisirColonneAleatoire(board);
    }

    /**
     * Cherche une colonne où le joueur peut gagner immédiatement
     * @return Le numéro de colonne ou -1 si aucun coup gagnant
     */
    private int trouverCoupGagnant(Board board, int jetonTest) {
        for (int col = 0; col < Board.COLONNES; col++) {
            if (peutGagnerAvec(board, col, jetonTest)) {
                return col;
            }
        }
        return -1;
    }

    /**
     * Simule un coup pour voir s'il fait gagner
     */
    private boolean peutGagnerAvec(Board board, int colonne, int jetonTest) {
        // Vérifier si la colonne est jouable
        if (!board.colonneValide(colonne)) {
            return false;
        }

        // Simuler le coup
        board.placerJeton(colonne, jetonTest);
        boolean victoire = board.verifierVictoire(jetonTest);
        board.retirerJeton(colonne); // Annuler la simulation

        return victoire;
    }

    /**
     * Choisit une colonne au hasard parmi celles disponibles
     */
    private int choisirColonneAleatoire(Board board) {
        List<Integer> colonnesValides = new ArrayList<>();

        for (int col = 0; col < Board.COLONNES; col++) {
            if (board.colonneValide(col)) {
                colonnesValides.add(col);
            }
        }

        int index = random.nextInt(colonnesValides.size());
        return colonnesValides.get(index);
    }

    /**
     * Fait une pause (effet de réflexion)
     */
    private void pause(int millisecondes) {
        try {
            Thread.sleep(millisecondes);
        } catch (InterruptedException e) {
            // Ignorer
        }
    }

    @Override
    public int getJeton() {
        return jeton;
    }

    @Override
    public String getNom() {
        return nom;
    }
}