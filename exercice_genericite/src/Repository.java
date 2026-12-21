import java.util.List;

public interface Repository<T extends Entite> {
    void ajouter(T element);
    T rechercherParId(int id);
    void supprimer(int id);
    List<T> trouverTous();
}
