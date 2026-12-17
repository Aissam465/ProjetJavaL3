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


    char getSymboleGrandObstacle(){return 'A';}
    char getSymbolePetitObstacle(){return 'R';}
    char getSymboleChampigon(){return 'C';}
    char getSymboleAliment(){return 'B';}
    char getSymboleAnimal(){return 'S';}
}