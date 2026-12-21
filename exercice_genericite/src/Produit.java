public class Produit extends Entite{
    private String nom;
    private float prix;

    public Produit() {
    }

    public Produit(int id, String nom, float prix) {
        super(id);
        this.nom = nom;
        this.prix = prix;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public float getPrix() {
        return prix;
    }

    public void setPrix(float prix) {
        this.prix = prix;
    }

    @Override
    public String toString() {
        return super.toString() +
                nom + " - " +
                prix + " DH";
    }
}