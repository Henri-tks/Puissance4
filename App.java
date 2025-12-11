import java.util.Scanner;

/**
 * Classe App - Point d'entrée du programme
 * Lance le jeu Puissance 4 avec statistiques
 */
public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Créer les joueurs
        Player joueur1 = new HumanPlayer("Joueur 1", 1);
        Player joueur2 = new AIPlayer("Robot", 2, 1);

        // Pour jouer à 2 humains :
        // Player joueur2 = new HumanPlayer("Joueur 2", 2);

        // Créer les statistiques
        Stats stats = new Stats();

        // Boucle pour rejouer
        boolean continuer = true;

        while (continuer) {
            // Nouvelle partie
            Game partie = new Game(joueur1, joueur2);
            partie.demarrer();

            // Mettre à jour les stats
            mettreAJourStats(stats, partie);

            // Afficher les stats
            stats.afficher(joueur1.getNom(), joueur2.getNom());

            // Demander si on rejoue
            System.out.print("\nRejouer ? (o/n) : ");
            String reponse = scanner.next();
            continuer = reponse.equalsIgnoreCase("o");
        }

        System.out.println("\nMerci d'avoir joué !");
    }

    /**
     * Met à jour les statistiques après une partie
     */
    private static void mettreAJourStats(Stats stats, Game partie) {
        Player gagnant = partie.getGagnant();

        if (gagnant == null) {
            stats.ajouterMatchNul();
        } else if (gagnant.getJeton() == 1) {
            stats.ajouterVictoireJ1();
        } else {
            stats.ajouterVictoireJ2();
        }
    }
}
