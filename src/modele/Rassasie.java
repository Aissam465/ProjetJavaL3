package modele;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Rassasie implements EtatFaim {

    private int toursRestants;

    public Rassasie(int toursRestants){
        this.toursRestants = toursRestants;
    }

    @Override
    public String getCouleur() { return  "\u001B[34m"; } //bleu

    @Override
    public void agir(Animal animal, Carte carte){
        Case caseAnimal = carte.getCaseAnimal(animal);
        List<Case> casesVoisines = carte.voisines(caseAnimal);
        List<Case> casesVides = new ArrayList<>();
        for (Case caseVoisine : casesVoisines) {
            if (caseVoisine.estLibre()){
                casesVides.add(caseVoisine);
            }
        }

        if (!casesVides.isEmpty()) {
            Random random = new Random();
            int indice = random.nextInt(casesVides.size());
            Case caseAleatoire = casesVides.get(indice);
            carte.deplacer(animal, caseAleatoire);
        }  

        toursRestants --;
        if (toursRestants <= 0){
            animal.changerEtat(new Affame());
        }

    }


}