package modele;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Affame implements EtatFaim {

    //Besoin de definir les methodes getCaseAnimal(Animal animal) dans la classe Carte et voisines(Case case) dans la classe Carte
    //Besoin de getObjet()-->Objet dans la classe Case et getType()-->TypeAliment dans Nourriture
    //Besoin de estProchePersonnage(Case c) et deplacer(Animal animal, Case destination) dans Carte
    //Besoin de retirerObjet() et estLibre() dans Case
    @Override
    public void agir(Animal animal, Carte carte) {
        Case caseAnimal = carte.getCaseAnimal(animal);
        List<Case> casesVoisines = carte.voisines(caseAnimal);
        List<Case> casesVides = new ArrayList<>();
        Case caseChampi = null;
        
        for (Case caseVoisine : casesVoisines){
            Objet objetCase = caseVoisine.getObjet();
            if (casesVoisine.estLibre()){
                casesVides.add(caseVoisine);
            }
            if (objetCase instanceof Nourriture){
                Nourriture nourriture = (Nourriture) objetCase;
                if (nourriture.getType() == TypeAliment.CHAMPIGNON){
                    caseChampi = caseVoisine;
                }
                if (nourriture.getType() == animal.getAlimentFavori()){
                    boolean proche = carte.estProchePersonnage(caseVoisine);
                    caseVoisine.retirerObjet();
                    carte.deplacer(animal, caseVoisine);
                    animal.manger(nourriture, proche);
                    return;
                }
            }
        }
        if (caseChampi != null){
            Objet objetCase = caseChampi.getObjet();
            Nourriture nourriture = (Nourriture) objetCase;
            boolean proche = carte.estProchePersonnage(caseChampi);
            caseChampi.retirerObjet();
            carte.deplacer(animal, caseChampi);
            animal.manger(nourriture, proche);
            return;
        }
        if (!casesVides.isEmpty()) {
            Random random = new Random();
            int indice = random.nextInt(casesVides.size());
            Case caseAleatoire = casesVides.get(indice);
            carte.deplacer(animal, caseAleatoire);
        }

        
    }

}