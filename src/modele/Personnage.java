package modele;

public class Personnage
{
    private Case position;
    private Inventaire inventaire;
    private Animal animalPorte;

    public Personnage(Case positionDepart)
    {
        this.position = positionDepart;

        // On place aussi le personnage sur la case de depart
        if (positionDepart != null)
        {
            positionDepart.setPersonnage(this);
        }

        this.inventaire = new Inventaire();
        this.animalPorte = null;
    }

    public Case getPosition()
    {
        return position;
    }

    public Inventaire getInventaire()
    {
        return inventaire;
    }

    public Animal getAnimalPorte()
    {
        return animalPorte;
    }

    // Deplacer le personnage vers une case
    public void seDeplacer(Case vers)
    {
        if (vers == null)
        {
            return;
        }

        // On ne peut pas aller sur une case avec un animal
        if (vers.getAnimal() != null)
        {
            return;
        }

        // Si il y a un decor, on verifie qu'on peut passer
        if (vers.getDecor() != null)
        {
            if (vers.getDecor().estFranchissable() == false)
            {
                return;
            }
        }

        // On retire le personnage de son ancienne case
        if (this.position != null)
        {
            this.position.setPersonnage(null);
        }

        // On met le personnage sur la nouvelle case
        this.position = vers;
        vers.setPersonnage(this);
    }

    // Ramasser l'objet present sur une case
    public void ramasser(Case c)
    {
        if (c == null)
        {
            return;
        }

        Objet objet = c.getObjet();
        if (objet != null)
        {
            inventaire.ajouter(objet);
            c.setObjet(null);
        }
    }

    // Deposer un objet de l'inventaire sur une case
    public void deposer(Objet objet, Case c)
    {
        if (objet == null || c == null)
        {
            return;
        }

        // On verifie que le joueur possede bien l'objet
        if (inventaire.contient(objet) == false)
        {
            return;
        }

        // On verifie qu'il n'y a pas deja un objet
        if (c.getObjet() != null)
        {
            return;
        }

        // Si il y a un decor bloquant, on ne pose rien
        if (c.getDecor() != null)
        {
            if (c.getDecor().estFranchissable() == false)
            {
                return;
            }
        }

        inventaire.retirer(objet);
        c.setObjet(objet);
    }

    // Lancer une nourriture sur une case voisine
    public void lancer(Nourriture n, Case c)
    {
        if (n == null || c == null)
        {
            return;
        }

        if (inventaire.contient(n) == false)
        {
            return;
        }

        if (estAdjacente(c) == false)
        {
            return;
        }

        if (c.getObjet() != null || c.getAnimal() != null)
        {
            return;
        }

        if (c.getDecor() != null)
        {
            if (c.getDecor().estFranchissable() == false)
            {
                return;
            }
        }

        inventaire.retirer(n);
        c.setObjet(n);
    }

    // Frapper un animal
    public void frapper(Animal a)
    {
        if (a != null)
        {
            a.recevoirCoup();
        }
    }

    // Reposer l'animal porte sur une case libre
    public void reposerAnimal(Case c)
    {
        if (this.animalPorte == null || c == null)
        {
            return;
        }

        if (c.estLibre())
        {
            c.setAnimal(this.animalPorte);
            this.animalPorte = null;
        }
    }

    private boolean estAdjacente(Case c)
    {
        if (this.position == null || c == null)
        {
            return false;
        }

        int lignePerso = this.position.getLigne();
        int colPerso = this.position.getColonne();
        int ligneC = c.getLigne();
        int colC = c.getColonne();


        if (ligneC == lignePerso - 1 && colC == colPerso)
        {
            return true;
        }

        if (ligneC == lignePerso + 1 && colC == colPerso)
        {
            return true;
        }

        if (ligneC == lignePerso && colC == colPerso + 1)
        {
            return true;
        }

        if (ligneC == lignePerso && colC == colPerso - 1)
        {
            return true;
        }

        return false;
    }
}