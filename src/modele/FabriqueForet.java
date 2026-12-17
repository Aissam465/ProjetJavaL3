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


    char getSymboleGrandObstacle(){return 'A';}
    char getSymbolePetitObstacle(){return 'B';}
    char getSymboleChampigon(){return 'C';}
    char getSymboleAliment(){return 'G';}
    char getSymboleAnimal(){return 'E';}

}