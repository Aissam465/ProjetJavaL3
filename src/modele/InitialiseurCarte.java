package modele;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Random;


public class InitialiseurCarte {

    private FabriqueTheme fabrique;
    private Map<String, FabriqueTheme> fabriques;
   
    


    public InitialiseurCarte(Map<String, FabriqueTheme> fabriques) {
        this.fabriques = fabriques;
    }

    public Carte creer(String theme) {
        choisirFabrique(theme);
        Carte carte = new Carte(35, 100);
        Random random = new Random();

        for (int l = 0; l < 35; l++) {
            for (int c = 0; c < 100; c++) {
                int tirage = random.nextInt(100);
                char symbole = ' ';
                if (tirage < 8) symbole =fabrique.getSymboleGrandObstacle();
                else if (tirage < 14) symbole = fabrique.getSymbolePetitObstacle();
                else if (tirage < 17) symbole = fabrique.getSymboleAliment();
                else if (tirage < 20) symbole = fabrique.getSymboleChampigon();
                else if (tirage < 21) symbole = fabrique.getSymboleAnimal();
                remplir(carte.getCase(l, c), symbole);
            }
        }
        Case depart = carte.getCase(17, 50);
        depart.vider();
        remplir(depart, '@');
        return carte;
    }

    public Carte charger(String fichier) throws IOException {
        List<String> lignes = Files.readAllLines(Path.of(fichier));
        choisirFabrique(lignes.get(0).trim());
        int hauteur = Integer.parseInt(lignes.get(1).trim());
        int largeur = Integer.parseInt(lignes.get(2).trim());
        Carte carte = new Carte(hauteur, largeur);

        for (int l = 0; l < hauteur; l++) {
            String ligne = lignes.get(l + 3);
            for (int c = 0; c < largeur; c++) {
                char symbole = c < ligne.length() ? ligne.charAt(c) : ' ';
                remplir(carte.getCase(l, c), symbole);
            }
        }
        return carte;
    }

    private void choisirFabrique(String theme) {
    fabrique = fabriques.get(theme);

    if (fabrique == null) {
        throw new IllegalArgumentException("Thème inconnu : " + theme);
    }
}

    private void remplir(Case cas, char symbole) {

        if (symbole == fabrique.getSymboleGrandObstacle()) {
            cas.setDecor(fabrique.creerObstacle());
        }
        else if (symbole == fabrique.getSymbolePetitObstacle()) {
            cas.setDecor(fabrique.creerAbriBas());
        }
        else if (symbole == fabrique.getSymboleAliment()) {
            cas.setObjet(fabrique.creerAlimentFavori());
        }
        else if (symbole == fabrique.getSymboleChampigon()) {
            cas.setObjet(fabrique.creerChampignon());
        }
        else if (symbole == fabrique.getSymboleAnimal()) {
            cas.setAnimal(fabrique.creerAnimal());
        }
        else if (symbole == '@') {
            new Personnage(cas);
        }
        else if (symbole == ' ') {
            cas.setDecor(new vide());
        }
    }
}