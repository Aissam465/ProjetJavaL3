package modele;

public abstract class Animal {

    private boolean ami;
    private int dureeSatiete;
    private TypeAliment alimentFavori;
    private EtatFaim etat;
    private RegleAmitie amitie;


    protected Animal(int dureeSatiete, TypeAliment alimentFavori, RegleAmitie amitie) {
        this.ami = false;
        this.dureeSatiete = dureeSatiete;
        this.alimentFavori = alimentFavori;
        this.etat = new Affame();
        this.amitie = amitie;
    }

    public void changerEtat(EtatFaim etat) {
        this.etat = etat;
    }

    public void devenirAmi() {
        this.ami = true;
    }

    public void recevoirCoup() {
        this.ami = false;
        amitie.reinitialiser();
    }

    public void jouerTour(Carte carte) {
        etat.agir(this, carte);
    }

    public void manger(Nourriture nourriture, boolean proche) {
        amitie.apresRepas(this, proche);
        this.changerEtat(new Rassasie(dureeSatiete));
    }

    public TypeAliment getAlimentFavori(){
        return alimentFavori;
    }

    public boolean estAmi() {
        return ami;
    }

    public EtatFaim getEtat() {
        return etat;
    }

    public abstract char getSymbole();

    public String getCouleur() {
        return ami ?  "\u001B[35m" : etat.getCouleur(); //violet si ami
    }

    public String getCouleurfond() { return "\u001B[43m"; } //jaune

}