/**
 * Interface Player - Définit ce qu'un joueur doit savoir faire
 * Permet d'avoir des joueurs humains ou des IA
 */
public interface Player {

    /**
     * Demande au joueur de choisir une colonne
     * @param board La grille actuelle
     * @return Le numéro de colonne choisi (0-6) ou -1 pour annuler
     */
    int choisirColonne(Board board);

    /**
     * @return Le numéro du jeton du joueur (1 ou 2)
     */
    int getJeton();

    /**
     * @return Le nom du joueur
     */
    String getNom();
}
