package mastermind.modele;

public class Resultat {

    // Les deux compteurs de la réponse. final : un résultat ne change plus
    // une fois calculé (le joueur relit les anciens essais).
    private final int bienPlaces;
    private final int malPlaces;

    public Resultat(int bienPlaces, int malPlaces) {
        this.bienPlaces = bienPlaces;
        this.malPlaces = malPlaces;
    }

    public int getBienPlaces() {
        return bienPlaces;
    }

    public int getMalPlaces() {
        return malPlaces;
    }
}