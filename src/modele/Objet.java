package modele;

public abstract class Objet {
    private String nom;

    protected Objet(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }


}

