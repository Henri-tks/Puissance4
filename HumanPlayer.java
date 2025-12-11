import java.util.Scanner;

public class HumanPlayer implements Player {
    private String name;
    private int token;
    private Scanner scanner;

    public HumanPlayer(String name, int token) {
        this.name = name;
        this.token = token;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public int getMove(Board board) {
        System.out.print(name + " (Col 0-6 ou -1 pour retour): ");
        while (!scanner.hasNextInt()) {
            scanner.next(); // vider le buffer
            System.out.print("Entrez un chiffre valide: ");
        }
        return scanner.nextInt();
    }

    @Override
    public int getToken() { return token; }
    @Override
    public String getName() { return name; }
}