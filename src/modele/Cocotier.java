package modele;

public class Cocotier extends Decor {

    @Override
    public boolean estFranchissable() {
        return false;
    }

    public char getSymbole() { return 'A'; }

    @Override
    public String getCouleur() { return "\u001B[32m"; } //vert

   @Override
    public String getCouleurfond() { return "\u001B[40m"; } //noir


}