package modele;

public class Case {
    private int ligne;
    private int colonne;
    private Decor decor =new vide();
    private Objet objet;
    private Animal animal;
    private Personnage personnage;


    public Case(int Ligne, int colonne) {
        this.ligne = Ligne;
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

    public boolean estAccessible() {
        return animal == null && personnage == null && (decor == null || decor.estFranchissable());
    }

    public void vider() {
        decor = new vide();
        objet = null;
        animal = null;
        personnage = null;
    }

    public String getCouleur() {
        if (personnage != null) return personnage.getCouleur();
        if (animal != null) {
            
            String couleurDecor = decor.getCouleurOccupant();
            return couleurDecor != null ? couleurDecor : animal.getCouleur();
        }
        if (objet != null) return objet.getCouleur();
        return decor.getCouleur();
        
    }



    public String getCouleurfond() {
        if (personnage != null ) return personnage.getCouleurfond();
        else if (animal != null && decor.getCouleurOccupant() != null) return decor.getCouleurfond();
        else if(animal!=null) return animal.getCouleurfond();
        else if (objet!=null) return objet.getCouleurfond();
        else return decor.getCouleurfond();
    }

    public char getSymbole() {
        if (personnage != null) return '@';
        if (animal != null) return animal.getSymbole();
        if (objet != null) return objet.getSymbole();
        if (decor != null) return decor.getSymbole();
        return ' ';
    }


}
