package modele;

public abstract class Objet {
    private String nom;

    public abstract char getSymbole();
    

    protected Objet(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }
    
    public abstract String getCouleur();

    public abstract String getCouleurfond() ;


}

