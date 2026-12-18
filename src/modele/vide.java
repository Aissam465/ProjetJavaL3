package modele;

public class vide extends Decor {
    @Override
    public boolean estFranchissable() {
        return true;
    }

    public char getSymbole() { return ' '; }

    @Override
    public String getCouleur() { return "\u001B[32m"; } //vert

   @Override
    public String getCouleurfond() { return "\u001B[42m"; } //vert


}
    

