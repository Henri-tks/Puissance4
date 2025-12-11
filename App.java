public class App {
    public static void main(String[] args) {
        // --- BONUS: TESTS UNITAIRES ---
        System.out.println("Lancement des Tests Unitaires...");
        runTests();
        System.out.println("Tests passés avec succès !\n");

        // --- CONFIGURATION DU JEU ---
        // Tu peux changer ici pour HumanPlayer vs HumanPlayer
        Player p1 = new HumanPlayer("Vous", 1);
        Player ai = new AIPlayer("Robot", 2, 1); 

        Game game = new Game(p1, ai);
        game.start();
    }

    // Système simple de tests unitaires
    public static void runTests() {
        Board b = new Board();
        
        // Test 1: Colonne vide au début
        assert b.getGrid()[5][0] == 0 : "Erreur Init";
        
        // Test 2: Gravité
        b.dropToken(0, 1);
        assert b.getGrid()[5][0] == 1 : "Erreur Gravité";
        
        // Test 3: Victoire Verticale
        b = new Board(); // Reset
        b.dropToken(0, 1);
        b.dropToken(0, 1);
        b.dropToken(0, 1);
        b.dropToken(0, 1);
        assert b.checkWin(1) : "Erreur Victoire Verticale";
        
        // Test 4: Undo
        b.removeToken(0);
        assert !b.checkWin(1) : "Erreur Undo";
    }
}