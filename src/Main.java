import controleur.Controleur;
import modele.FabriqueForet;
import modele.FabriqueJungle;
import modele.FabriqueTheme;
import modele.InitialiseurCarte;


import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        Map<String, FabriqueTheme> fabriques = new HashMap<>();
        fabriques.put("F", new FabriqueForet());
        fabriques.put("J", new FabriqueJungle());

        InitialiseurCarte initialiseur = new InitialiseurCarte(fabriques);
        Controleur controleur = new Controleur(initialiseur);
        controleur.demarrer();
    }
}
