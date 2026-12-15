package modele;

public class DeuxRepas implements RegleAmitie {

    private int nbRepas = 0;

    @Override
    public void apresRepas(Animal animal, boolean proche) {
        
        if (proche) {
            nbRepas++;
            if (nbRepas >= 2) {
                animal.devenirAmi();
            }
        } else {
            reinitialiser();
        }
    }
    
    @Override
    public void reinitialiser() {
        nbRepas = 0;
    }
 
}