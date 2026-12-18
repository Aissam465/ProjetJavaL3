package modele;

public class Banane extends Nourriture {

    public Banane() {
        super("Banane", TypeAliment.BANANE);
    }

    @Override
    public char getSymbole() { return 'B'; }

    @Override
    public String getCouleur() { return "\u001B[33m"; } //jaune

   @Override
    public String getCouleurfond() { return "\u001B[41m"; } //blanc
}
