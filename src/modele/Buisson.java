package modele;

public class Buisson extends Decor {
    @Override
    public char getSymbole() { return 'B'; }

    @Override
    public String getCouleurOccupant() { return "\u001B[33m"; } //jaune

    @Override
    public boolean estFranchissable() {
        return true;
    }

    @Override
    public String getCouleur() { return "\u001B[32m"; } //vert

   @Override
    public String getCouleurfond() { return "\u001B[40m"; } //noir

}