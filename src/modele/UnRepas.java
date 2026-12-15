package modele;

public class UnRepas implements RegleAmitie {

    @Override
    public void apresRepas(Animal animal, boolean proche) {
        
        if (proche) {
            animal.devenirAmi();
        }
    }

    @Override
    public void reinitialiser() {
        // Pas besoin car l'ecureuil n'a pas de compteur de repas
    }
 
}