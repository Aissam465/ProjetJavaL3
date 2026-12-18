package modele;

public class FabriqueForet implements FabriqueTheme {
    public Animal creerAnimal() { 
        return new Ecureuil(); 
    }

    public Decor creerObstacle() {
        return new Arbre(); 
        }

    public Decor creerAbriBas() { 
        return new Buisson(); 

    }

    public Nourriture creerAlimentFavori() {
        return new Gland(); 
        }

    public Nourriture creerChampignon() {
        return new Champignon(); 
        }


    public char getSymboleGrandObstacle(){return 'A';}
    public char getSymbolePetitObstacle(){return 'B';}
    public char getSymboleChampigon(){return 'C';}
    public char getSymboleAliment(){return 'G';}
    public char getSymboleAnimal(){return 'E';}
}