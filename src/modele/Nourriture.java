package modele;

public abstract class Nourriture extends Objet {
    private TypeAliment type;

    protected Nourriture(String nom, TypeAliment type) {
        super(nom);
        this.type = type;
    }

    public TypeAliment getType() {
        return type;
    }


}
