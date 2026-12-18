package vue;

import modele.Carte;

import modele.Case;
import modele.Objet;

import java.util.List;
import java.util.Scanner;

public class Ihm {

    private final Scanner scanner;

    public Ihm() {
        scanner = new Scanner(System.in);
    }

    public void afficherBienvenue() {
        System.out.println("==================================");
        System.out.println("       BIENVENUE");
        System.out.println("==================================");
    }

    public int menuDemarrage() {
        System.out.println();
        System.out.println("1. Créer une nouvelle carte");
        System.out.println("2. Charger une carte");
        System.out.println("0. Quitter");
        return lireEntier("Votre choix : ");
    }

    public String choisirTheme() {
        System.out.println();
        System.out.println("Choisissez un thème :");
        System.out.println("F. Forêt");
        System.out.println("J. Jungle");
        System.out.println("0. Retour");
        System.out.print("Votre choix : ");

        String choix = scanner.nextLine().trim().toUpperCase();

        if (choix.equals("F") || choix.equals("J")) {
            return choix;
        }
        if (!choix.equals("0")) {
            afficherMessage("Thème invalide.");
        }
        return null;
    }

    public String demanderFichier() {
        System.out.print("Chemin du fichier de carte (ex : ressources/cartes/carte.txt) : ");
        return scanner.nextLine().trim();
    }

    public int menuJeu() {
        System.out.println();
        System.out.println("1. Se déplacer");
        System.out.println("2. Ramasser");
        System.out.println("3. Déposer un objet");
        System.out.println("4. Lancer de la nourriture");
        System.out.println("5. Frapper un animal");
        System.out.println("6. Reposer l'animal");
        System.out.println("0. Retour au menu principal");
        return lireEntier("Votre choix : ");
    }

    /** Renvoie {ligne, colonne} ou null. */
    public int[] demanderDirection() {
        System.out.println("a z e");
        System.out.println("q @ d");
        System.out.println("w x c");
        System.out.print("Direction : ");
        return switch (scanner.nextLine().trim().toLowerCase()) {
            case "a" -> new int[]{-1, -1};
            case "z" -> new int[]{-1, 0};
            case "e" -> new int[]{-1, 1};
            case "q" -> new int[]{0, -1};
            case "d" -> new int[]{0, 1};
            case "w" -> new int[]{1, -1};
            case "x" -> new int[]{1, 0};
            case "c" -> new int[]{1, 1};
            default -> null;
        };
    }

    public Objet choisirObjet(List<Objet> objets) {
        for (int i = 0; i < objets.size(); i++) {
            System.out.println((i + 1) + ". " + objets.get(i).getClass().getSimpleName());
        }
        int choix = lireEntier("Quel objet ? ");
        return choix >= 1 && choix <= objets.size() ? objets.get(choix - 1) : null;
    }

    public void afficherCarte(Carte carte) {
        System.out.println();
        for (int l = 0; l < carte.getHauteur(); l++) {
            StringBuilder texte = new StringBuilder();
            for (int c = 0; c < carte.getLargeur(); c++) {
                Case cas = carte.getCase(l, c);
                texte.append(colorer(cas.getSymbole(), cas.getCouleur(), cas.getCouleurfond()));
            }
            System.out.println(texte);
        }
    }

    private String colorer(char symbole, String couleur,String couleurfond ) {
        
        return  couleurfond+couleur+ symbole + "\u001B[0m";
    }

    private int lireEntier(String message) {
        System.out.print(message);
        String saisie = scanner.nextLine().trim();

        try {
            return Integer.parseInt(saisie);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void afficherMessage(String message) {
        System.out.println(message);
    }

    public void fermer() {
        scanner.close();
    }
}
