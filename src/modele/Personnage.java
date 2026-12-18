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
    public boolean seDeplacer(Case vers)
    {
        if (vers == null)
        {
            return false;
        }

        // On ne peut pas aller sur une case avec un animal
        if (vers.getAnimal() != null)
        {
            return false;
        }

        // Si il y a un decor, on verifie qu'on peut passer
        if (vers.getDecor() != null)
        {
            if (vers.getDecor().estFranchissable() == false)
            {
                return false;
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
        return true;
    }

    // Ramasser l'objet present sur une case
    public boolean ramasser(Case c)
    {
        if (c == null)
        {
            return false;
        }

        // un animal ami peut etre pris dans les bras
        Animal animal = c.getAnimal();
        if (animal != null && animal.estAmi() && animalPorte == null)
        {
            animalPorte = animal;
            c.setAnimal(null);
            return true;
        }

        Objet objet = c.getObjet();
        if (objet == null)
        {
            return false;
        }
        inventaire.ajouter(objet);
        c.setObjet(null);
        return true;
    }

    // Deposer un objet de l'inventaire sur une case
    public boolean deposer(Objet objet, Case c)
    {
        if (!c.estLibre())
        {
            return false;
        }
        if (objet == null || c == null)
        {
            return false;
        }

        // On verifie que le joueur possede bien l'objet
        if (inventaire.contient(objet) == false)
        {
            return false;
        }

        // On verifie qu'il n'y a pas deja un objet
        if (c.getObjet() != null)
        {
            return  false;
        }

        // Si il y a un decor bloquant, on ne pose rien
        if (c.getDecor() != null || c.getAnimal() != null || c.getPersonnage() != null)
        {
            if (c.getDecor().estFranchissable() == false)
            {
                return false;
            }
        }

        inventaire.retirer(objet);
        c.setObjet(objet);
        return true;
    }

    // Lancer une nourriture sur une case voisine
    public boolean lancer(Nourriture n, Case c)
    {
        if (n == null || c == null)
        {
            return false;
        }

        if (inventaire.contient(n) == false)
        {
            return false;
        }

        if (estAdjacente(c) == false)
        {
            return false;
        }

        if (c.getObjet() != null || c.getAnimal() != null)
        {
            return false;
        }

        if (c.getDecor() != null)
        {
            if (c.getDecor().estFranchissable() == false)
            {
                return false;
            }
        }

        inventaire.retirer(n);
        c.setObjet(n);
        return true;
    }

    // Frapper un animal
    public boolean frapper(Animal a)
    {
        if (a != null)
        {
            a.recevoirCoup();
            return true;
        }
        return false;
    }

    // Reposer l'animal porte sur une case libre
    public boolean reposerAnimal(Case c)
    {
        if (this.animalPorte == null || c == null)
        {
            return false;
        }

        if (c.estLibre())
        {
            c.setAnimal(this.animalPorte);
            this.animalPorte = null;
            return true;
        }
        return false;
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


    public String getCouleur() { return "\u001B[35m"; } //violet

    public String getCouleurfond() { return "\u001B[47m"; } //blanc

    
}