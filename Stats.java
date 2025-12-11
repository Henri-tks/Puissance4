/**
 * Classe Stats - Statistiques très simples
 */
public class Stats {

    // === ATTRIBUTS ===
    private int victoiresJoueur1;
    private int victoiresJoueur2;
    private int matchsNuls;

    // === CONSTRUCTEUR ===
    public Stats() {
        victoiresJoueur1 = 0;
        victoiresJoueur2 = 0;
        matchsNuls = 0;
    }

    // === MÉTHODES ===

    /**
     * Ajoute une victoire au joueur 1
     */
    public void ajouterVictoireJ1() {
        victoiresJoueur1++;
    }

    /**
     * Ajoute une victoire au joueur 2
     */
    public void ajouterVictoireJ2() {
        victoiresJoueur2++;
    }

    /**
     * Ajoute un match nul
     */
    public void ajouterMatchNul() {
        matchsNuls++;
    }

    /**
     * Retourne le nombre total de parties jouées
     */
    public int totalParties() {
        return victoiresJoueur1 + victoiresJoueur2 + matchsNuls;
    }

    /**
     * Affiche les statistiques
     */
    public void afficher(String nomJ1, String nomJ2) {
        System.out.println();
        System.out.println("--- STATISTIQUES ---");
        System.out.println(nomJ1 + " : " + victoiresJoueur1 + " victoire(s)");
        System.out.println(nomJ2 + " : " + victoiresJoueur2 + " victoire(s)");
        System.out.println("Match nuls : " + matchsNuls);
        System.out.println("Total : " + totalParties() + " partie(s)");
        System.out.println("--------------------");
    }
}
