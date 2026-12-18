package modele;


public class Singe extends Animal {

    @Override
    public char getSymbole() { return 'S'; }

    public Singe(){
        super(3, TypeAliment.BANANE, new DeuxRepas());
    }


}