import java.util.ArrayList;
import java.util.List;

/**
 * Classe Game - Gère le déroulement d'une partie
 * Version corrigée : Le retour en arrière annule 2 coups (Joueur + IA)
 */
public class Game {

    // === ATTRIBUTS ===
    private Board board;
    private ConsoleView vue;
    private Player joueur1;
    private Player joueur2;
    private Player joueurActuel;
    private Player gagnant;
    
    // Historique des coups pour le Undo
    private List<Integer> historique;

    // === CONSTRUCTEUR ===
    public Game(Player joueur1, Player joueur2) {
        this.board = new Board();
        this.vue = new ConsoleView();
        this.joueur1 = joueur1;
        this.joueur2 = joueur2;
        this.joueurActuel = joueur1;
        this.gagnant = null;
        this.historique = new ArrayList<>();
    }

    // === MÉTHODE PRINCIPALE ===

    public void demarrer() {
        vue.afficherTitre();

        boolean partieFinie = false;

        while (!partieFinie) {
            vue.afficherGrille(board);

            int colonne = joueurActuel.choisirColonne(board);

            // --- GESTION DU RETOUR EN ARRIÈRE (-1) ---
            if (colonne == -1) {
                annulerTourComplet(); // On appelle la nouvelle fonction
                continue; // On recommence la boucle
            }
            // -----------------------------------------

            // Jouer le coup
            partieFinie = jouerCoup(colonne);
        }
    }

    /**
     * Retourne le gagnant (null si match nul)
     */
    public Player getGagnant() {
        return gagnant;
    }

    /**
     * Retourne true si c'est un match nul
     */
    public boolean estMatchNul() {
        return gagnant == null && board.estPleine();
    }

    // === MÉTHODES PRIVÉES ===

    /**
     * Annule les 2 derniers coups pour redonner la main au joueur humain
     * (Annule le coup de l'IA + le coup du joueur)
     */
    private void annulerTourComplet() {
        if (historique.isEmpty()) {
            vue.afficherErreur("Impossible d'annuler : aucun coup joué !");
            return;
        }

        // On annule jusqu'à 2 coups (pour contrer l'IA qui rejoue tout de suite)
        int coupsAAnnuler = 2;

        while (coupsAAnnuler > 0 && !historique.isEmpty()) {
            // 1. Récupérer le dernier coup de la liste
            int dernierIndex = historique.size() - 1;
            int derniereColonne = historique.get(dernierIndex);

            // 2. Le supprimer de la liste et du plateau
            historique.remove(dernierIndex);
            board.retirerJeton(derniereColonne);

            // 3. Changer de joueur (pour remonter le temps)
            changerJoueur();
            
            coupsAAnnuler--;
        }

        vue.afficherMessage("Retour en arrière effectué (Tour annulé).");
    }

    /**
     * Joue un coup et vérifie si la partie est finie
     */
    private boolean jouerCoup(int colonne) {
        if (!board.placerJeton(colonne, joueurActuel.getJeton())) {
            vue.afficherErreur("Coup invalide ! Réessayez.");
            return false;
        }

        // AJOUT : Sauvegarde dans l'historique
        historique.add(colonne);

        // Vérifier la victoire
        if (board.verifierVictoire(joueurActuel.getJeton())) {
            vue.afficherGrille(board);
            vue.afficherVictoire("VICTOIRE de " + joueurActuel.getNom() + " !");
            gagnant = joueurActuel;
            return true;
        }

        // Vérifier le match nul
        if (board.estPleine()) {
            vue.afficherGrille(board);
            vue.afficherMessage("Match Nul !");
            return true;
        }

        changerJoueur();
        return false;
    }

    /**
     * Passe au joueur suivant
     */
    private void changerJoueur() {
        if (joueurActuel == joueur1) {
            joueurActuel = joueur2;
        } else {
            joueurActuel = joueur1;
        }
    }

    public void reinitialiser() {
        this.board = new Board();
        this.joueurActuel = joueur1;
        this.gagnant = null;
        this.historique.clear();
    }
}