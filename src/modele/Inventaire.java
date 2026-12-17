package modele;

import java.util.ArrayList;
import java.util.List;

public class Inventaire
{
    private List<Objet> objets;

    public Inventaire()
    {
        this.objets = new ArrayList<>();
    }

    // Ajouter un objet dans l'inventaire
    public void ajouter(Objet objet)
    {
        if (objet != null)
        {
            objets.add(objet);
        }
    }

    // Retirer un objet de l'inventaire
    public void retirer(Objet objet)
    {
        if (objet != null)
        {
            objets.remove(objet);
        }
    }

    public boolean contient(Objet objet)
    {
        if (objet == null)
        {
            return false;
        }

        if (objets.contains(objet))
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public List<Objet> getObjets()
    {
        return objets;
    }
}