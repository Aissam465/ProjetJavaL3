package modele;

public class Case {
    private int ligne;
    private int colonne;
    private Decor decor;
    private Objet objet;
    private Animal animal;
    private Personnage personnage;


    public Case(int Ligne, int colonne) {
        this.ligne = ligne;
        this.colonne = colonne;
    }

    public void setDecor(Decor decor) {
        this.decor = decor;
    }

    public void setObjet(Objet objet) {
        this.objet = objet;
    }

    public void setAnimal(Animal animal) {
        this.animal = animal;
    }

    public void setPersonnage(Personnage personnage) {
        this.personnage = personnage;
    }

    public int getLigne() {
        return ligne;
    }

    public Personnage getPersonnage() {
        return personnage;
    }

    public Animal getAnimal() {
        return animal;
    }

    public Objet getObjet() {
        return objet;
    }

    public Decor getDecor() {
        return decor;
    }

    public int getColonne() {
        return colonne;
    }

    // stocke l'objet de référence dans une variable temporaire, vide la case puis retourne la variable temporaire comportant l'objet
    public Objet retirerObjet() {
        Objet temp = objet;
        objet = null;
        return temp;
    }

    public boolean estLibre() {
        return objet == null && animal == null && personnage == null && (decor == null || decor.estFranchissable());
    }


}
