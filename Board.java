/**
 * Classe Board - Gère la grille du Puissance 4
 * Responsabilité : stocker la grille et vérifier les règles du jeu
 */
public class Board {

    // === CONSTANTES ===
    public static final int LIGNES = 6;
    public static final int COLONNES = 7;
    public static final int VIDE = 0;

    // === ATTRIBUT ===
    private int[][] grille;

    // === CONSTRUCTEUR ===
    public Board() {
        grille = new int[LIGNES][COLONNES];
        // La grille est automatiquement remplie de 0 (VIDE)
    }

    // === GETTERS ===
    public int[][] getGrille() {
        return grille;
    }

    // === MÉTHODES PRINCIPALES ===

    /**
     * Place un jeton dans une colonne (le jeton tombe en bas)
     * @param colonne Numéro de colonne (0 à 6)
     * @param jeton   Numéro du joueur (1 ou 2)
     * @return true si le coup a réussi, false sinon
     */
    public boolean placerJeton(int colonne, int jeton) {
        // Vérifier si la colonne est valide
        if (!colonneValide(colonne)) {
            return false;
        }

        // Trouver la première case vide en partant du bas
        for (int ligne = LIGNES - 1; ligne >= 0; ligne--) {
            if (grille[ligne][colonne] == VIDE) {
                grille[ligne][colonne] = jeton;
                return true;
            }
        }

        return false;
    }

    /**
     * Retire le jeton du haut d'une colonne (pour annuler un coup)
     * @param colonne Numéro de colonne
     */
    public void retirerJeton(int colonne) {
        if (colonne < 0 || colonne >= COLONNES) {
            return;
        }

        // Trouver le premier jeton en partant du haut
        for (int ligne = 0; ligne < LIGNES; ligne++) {
            if (grille[ligne][colonne] != VIDE) {
                grille[ligne][colonne] = VIDE;
                return;
            }
        }
    }

    /**
     * Vérifie si une colonne peut recevoir un jeton
     */
    public boolean colonneValide(int colonne) {
        // Colonne dans les limites ET case du haut vide
        return colonne >= 0 && colonne < COLONNES && grille[0][colonne] == VIDE;
    }

    /**
     * Vérifie si la grille est pleine (match nul)
     */
    public boolean estPleine() {
        for (int c = 0; c < COLONNES; c++) {
            if (grille[0][c] == VIDE) {
                return false;
            }
        }
        return true;
    }

    /**
     * Vérifie si un joueur a gagné (4 jetons alignés)
     * @param jeton Numéro du joueur à vérifier
     */
    public boolean verifierVictoire(int jeton) {
        return verifierHorizontal(jeton)
            || verifierVertical(jeton)
            || verifierDiagonaleMontante(jeton)
            || verifierDiagonaleDescendante(jeton);
    }

    // === MÉTHODES PRIVÉES (vérification victoire) ===

    /**
     * Vérifie les alignements horizontaux (—)
     */
    private boolean verifierHorizontal(int jeton) {
        for (int ligne = 0; ligne < LIGNES; ligne++) {
            for (int col = 0; col < COLONNES - 3; col++) {
                if (quatreAlignes(ligne, col, 0, 1, jeton)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Vérifie les alignements verticaux (|)
     */
    private boolean verifierVertical(int jeton) {
        for (int ligne = 0; ligne < LIGNES - 3; ligne++) {
            for (int col = 0; col < COLONNES; col++) {
                if (quatreAlignes(ligne, col, 1, 0, jeton)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Vérifie les diagonales montantes (/)
     */
    private boolean verifierDiagonaleMontante(int jeton) {
        for (int ligne = 3; ligne < LIGNES; ligne++) {
            for (int col = 0; col < COLONNES - 3; col++) {
                if (quatreAlignes(ligne, col, -1, 1, jeton)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Vérifie les diagonales descendantes (\)
     */
    private boolean verifierDiagonaleDescendante(int jeton) {
        for (int ligne = 0; ligne < LIGNES - 3; ligne++) {
            for (int col = 0; col < COLONNES - 3; col++) {
                if (quatreAlignes(ligne, col, 1, 1, jeton)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Vérifie si 4 cases consécutives contiennent le même jeton
     * @param ligne     Ligne de départ
     * @param col       Colonne de départ
     * @param deltaLigne Direction verticale (-1, 0 ou 1)
     * @param deltaCol   Direction horizontale (-1, 0 ou 1)
     * @param jeton     Jeton à chercher
     */
    private boolean quatreAlignes(int ligne, int col, int deltaLigne, int deltaCol, int jeton) {
        for (int i = 0; i < 4; i++) {
            if (grille[ligne + i * deltaLigne][col + i * deltaCol] != jeton) {
                return false;
            }
        }
        return true;
    }
}
