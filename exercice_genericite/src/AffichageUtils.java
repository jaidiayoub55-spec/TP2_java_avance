import java.util.ArrayList;
import java.util.List;

public class AffichageUtils {
    public static <T> void afficherListe(List<T> elements){
        for (T element:elements) {
            System.out.println(element);
        }
    }
}