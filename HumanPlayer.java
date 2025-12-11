import java.util.Scanner;

/**
 * Classe HumanPlayer - Joueur humain qui entre ses coups au clavier
 */
public class HumanPlayer implements Player {

    // === ATTRIBUTS ===
    private String nom;
    private int jeton;
    private Scanner scanner;

    // === CONSTRUCTEUR ===
    public HumanPlayer(String nom, int jeton) {
        this.nom = nom;
        this.jeton = jeton;
        this.scanner = new Scanner(System.in);
    }

    // === MÉTHODES ===

    @Override
    public int choisirColonne(Board board) {
        // MODIFICATION ICI : On indique qu'on peut annuler
        System.out.print(nom + ", choisissez une colonne (0-6) ou -1 pour annuler : ");

        // Attendre une entrée valide
        while (!scanner.hasNextInt()) {
            scanner.next(); // Vider l'entrée invalide
            System.out.print("Erreur ! Entrez un nombre : ");
        }

        return scanner.nextInt();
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