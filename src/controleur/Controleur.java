package controleur;

import modele.Carte;
import modele.Case;
import modele.InitialiseurCarte;
import modele.Nourriture;
import modele.Objet;
import modele.Personnage;
import vue.Ihm;

import java.io.IOException;
import java.util.List;

public class Controleur {

    private final InitialiseurCarte initialiseur;
    private final Ihm ihm;

    public Controleur(InitialiseurCarte initialiseur) {
        this.initialiseur = initialiseur;
        this.ihm = new Ihm();
    }

    public void demarrer() {
        ihm.afficherBienvenue();

        boolean continuer = true;
        while (continuer) {
            int choix = ihm.menuDemarrage();

            if (choix == 1) {
                Carte carte = nouvelleCarte();
                if (carte != null) {
                    jouer(carte);
                }
            } else if (choix == 2) {
                Carte carte = chargerCarte();
                if (carte != null) {
                    jouer(carte);
                }
            } else if (choix == 0) {
                continuer = false;
            } else {
                ihm.afficherMessage("Choix invalide.");
            }
        }

        ihm.afficherMessage("À bientôt !");
        ihm.fermer();
    }

    private Carte nouvelleCarte() {
        String theme = ihm.choisirTheme();
        if (theme == null) {
            return null;
        }

        try {
            return initialiseur.creer(theme);
        } catch (IllegalArgumentException e) {
            ihm.afficherMessage(e.getMessage());
            return null;
        }
    }

    private Carte chargerCarte() {
        String fichier = ihm.demanderFichier();
        if (fichier == null || fichier.isBlank()) {
            ihm.afficherMessage("Nom de fichier invalide.");
            return null;
        }

        try {
            return initialiseur.charger(fichier);
        } catch (IOException | IllegalArgumentException e) {
            ihm.afficherMessage("Impossible de charger la carte : " + e.getMessage());
            return null;
        }
    }

    private void jouer(Carte carte) {
        
        while (true) {
            ihm.afficherCarte(carte);
            int choix = ihm.menuJeu();

            if (choix == 0) {
                return;
            }
            if (choix < 1 || choix > 6) {
                ihm.afficherMessage("Choix invalide.");
            } else if (executer(choix, carte)) {
                carte.jouerAnimaux();
            }
        }
    }

    private boolean executer(int choix, Carte carte) {
        int[] d = ihm.demanderDirection();
        if (d == null) {
            ihm.afficherMessage("Direction invalide.");
            return false;
        }
        Case depart = carte.getCasePersonnage();
        Case cible = carte.getCase(depart.getLigne() + d[0], depart.getColonne() + d[1]);
        if (cible == null) {
            ihm.afficherMessage("Vous êtes au bord de la carte.");
            return false;
        }
        Personnage perso = depart.getPersonnage();
        boolean reussi = switch (choix) {
            case 1 -> perso.seDeplacer( cible);
            case 2 -> perso.ramasser(cible);
            case 3 ->deposer(perso, cible);
            case 4 ->lancer(perso, cible);
            case 5 -> perso.frapper(cible.getAnimal());
            case 6 -> perso.reposerAnimal(cible);
            default -> false;
        };
        if (!reussi) ihm.afficherMessage("Action impossible.");
        return reussi;
    }

    private boolean deposer(Personnage perso, Case cible) {
        if (perso.getInventaire().getObjets().isEmpty()) return false;
        
        return perso.deposer(ihm.choisirObjet(perso.getInventaire().getObjets()), cible);
    }

    private boolean lancer(Personnage perso, Case cible) {
            if (perso.getInventaire().getObjets().isEmpty())return false;
           
            return  perso.deposer(ihm.choisirObjet(perso.getInventaire().getObjets().stream().filter(o -> o instanceof Nourriture).toList()), cible);
    }    
}

