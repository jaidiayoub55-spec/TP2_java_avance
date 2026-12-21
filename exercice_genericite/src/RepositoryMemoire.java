import java.util.ArrayList;

public class RepositoryMemoire<T extends Entite> implements Repository<T> {
    private ArrayList<T> elements =new ArrayList<>();

    @Override
    public void ajouter(T element){
        elements.add(element);
    }

    @Override
    public T rechercherParId(int id){
        for (T element:elements){
            if (element.getId() == id) {
                return element;
            }
        }
        return null;
    }

    @Override
    public void supprimer(int id){
        for (var element:elements){
            if (element.getId() == id){
                elements.remove(element);
                System.out.println("client supprimé avec succes");
                return;
            }
        }
        System.out.println("element introuvable");
    }

    @Override
    public ArrayList<T> trouverTous(){
            return elements;
    }
}