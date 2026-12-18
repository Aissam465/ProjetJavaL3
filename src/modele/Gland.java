package modele;

public class Gland extends Nourriture {

    @Override
    public char getSymbole() { return 'G'; }

    public Gland() {
        super("Gland", TypeAliment.GLAND);
    }
    @Override
    public String getCouleur() { return "\u001B[33m"; } //jaune

   @Override
    public String getCouleurfond() { return "\u001B[41m"; } //blanc
}
