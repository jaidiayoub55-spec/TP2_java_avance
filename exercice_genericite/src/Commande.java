public class Commande extends Entite{
    private float montant;

    public Commande() {
    }

    public Commande(int id, float montant) {
        super(id);
        this.montant = montant;
    }

    public float getMontant() {
        return montant;
    }

    public void setMontant(float montant) {
        this.montant = montant;
    }

    @Override
    public String toString() {
        return super.toString() + montant +
                " DH";
    }
}