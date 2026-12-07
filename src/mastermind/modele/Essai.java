package mastermind.modele;

public class Essai {

    // Une ligne du plateau : ce qui a été joué ET la réponse obtenue.
    // final : une ligne jouée ne change plus jamais.
    private final Combinaison proposition;
    private final Resultat resultat;

    public Essai(Combinaison proposition, Resultat resultat) {
        this.proposition = proposition;
        this.resultat = resultat;
    }

    public Combinaison getProposition() {
        return proposition;
    }

    public Resultat getResultat() {
        return resultat;
    }
}