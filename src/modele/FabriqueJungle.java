package modele;

public class FabriqueJungle implements FabriqueTheme {

    public Animal creerAnimal() {
        return new Singe();
    }

    public Decor creerObstacle() {
        return new Cocotier();
    }

    public Decor creerAbriBas() {
        return new PetitRocher();
    }

    public Nourriture creerAlimentFavori() {
        return new Banane();
    }

    public Nourriture creerChampignon() {
        return new Champignon();
    }


    public char getSymboleGrandObstacle(){return 'A';}
    public char getSymbolePetitObstacle(){return 'R';}
    public char getSymboleChampigon(){return 'C';}
    public char getSymboleAliment(){return 'B';}
    public char getSymboleAnimal(){return 'S';}
}