package modele;

public class Champignon extends Nourriture {

    public Champignon() {
        super("Champignon", TypeAliment.CHAMPIGNON);
    }

    public char getSymbole() { return 'C'; }

    @Override
    public String getCouleur() { return "\u001B[93m"; } //orange

   @Override
    public String getCouleurfond() { return "\u001B[47m"; } //noir

}
