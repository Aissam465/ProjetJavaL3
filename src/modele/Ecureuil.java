package modele;


public class Ecureuil extends Animal {

    public char getSymbole() { return 'E'; }


    public Ecureuil(){
        super(5, TypeAliment.GLAND, new UnRepas());
    }

    


}