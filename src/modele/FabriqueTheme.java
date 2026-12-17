package modele;

public interface FabriqueTheme {
    Animal creerAnimal();
    Decor creerObstacle();
    Decor creerAbriBas();
    Nourriture creerAlimentFavori();
    Nourriture creerChampignon();

    char getSymboleGrandObstacle();
    char getSymbolePetitObstacle();
    char getSymboleChampigon();
    char getSymboleAliment();
    char getSymboleAnimal();
}