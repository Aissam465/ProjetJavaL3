package modele;

public class PetitRocher extends Decor {

    public char getSymbole() { return 'R'; }


    @Override
    public boolean estFranchissable() {
        return true;
    }

    @Override
    public String getCouleur() { return "\u001B[32m"; } //vert

   @Override
    public String getCouleurfond() { return "\u001B[40m"; } //noir

}