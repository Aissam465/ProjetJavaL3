package modele;

import java.util.ArrayList;
import java.util.List;


public class Carte {
    private int hauteur;
    private int largeur;
    private Case[][] grille;

    public Carte(int hauteur, int largeur) {
        this.hauteur = hauteur;
        this.largeur = largeur;
        this.grille = new Case[hauteur][largeur];

        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                grille[i][j] = new Case(i, j);
            }
        }

    }

    public int getHauteur() {
        return hauteur;
    }

    public int getLargeur() {
        return largeur;
    }


    public Case getCase(int ligne, int colonne) {
        if (ligne >= 0 && ligne < hauteur && colonne >= 0 && colonne < largeur) {
            return grille[ligne][colonne];
        } else {
            return null;
        }
    }

    public Case getCaseAnimal(Animal animal) {

        if (animal == null) {
            return null;
        }
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                if (grille[i][j].getAnimal() == animal) {
                    return grille[i][j];
                }

            }
        }

        return null;
    }
    // Recherchez les vosins d'une case
    public List<Case> voisines(Case c)
    {
        List<Case> voisins= new ArrayList<>();
        // Si c est null on renvoie la liste vide
        if ( c == null)
        {
            return voisins;
        }

        int ligne = c.getLigne();
        int colonne = c.getColonne();

        Case voisinNord = getCase(ligne-1,colonne);
        if ( voisinNord != null)
        {
            voisins.add(voisinNord);
        }

        Case voisinEst = getCase(ligne,colonne+1);
        if ( voisinEst != null  )
        {
            voisins.add(voisinEst);
        }

        Case voisinOuest = getCase(ligne,colonne-1);
        if ( voisinOuest != null  )
        {
            voisins.add(voisinOuest);
        }

        Case voisinSud = getCase(ligne+1,colonne);
        if ( voisinSud != null  )
        {
            voisins.add(voisinSud);
        }

        return voisins;
    }

    public boolean estProchePersonnage(Case c)
    {
        for ( Case voisine : voisines(c))
        {
            if (voisine.getPersonnage() != null)
            {
                return true;
            }
        }
        return false;
    }

    public void deplacer(Animal animal, Case destination)
    {
        Case origine = getCaseAnimal(animal);

        if (origine != null && destination != null)
        {
            origine.setAnimal(null);
            destination.setAnimal(animal);
        }
    }

    public void jouerAnimaux()
    {
        List<Animal> animaux= new ArrayList<>();

        for (int i=0; i < hauteur;i++)
        {
            for(int j=0; j<largeur;j++)
            {
                if (grille[i][j].getAnimal() != null)
                {
                    animaux.add(getCase(i,j).getAnimal());
                }
            }
        }

        for (Animal a : animaux)
        {
            a.jouerTour(this);
        }
    }

    public Case getCasePersonnage() {
        for (Case[] ligne : grille) {
            for (Case c : ligne) {
                if (c.getPersonnage() != null) return c;
            }
        }
        return null;
    }




}
