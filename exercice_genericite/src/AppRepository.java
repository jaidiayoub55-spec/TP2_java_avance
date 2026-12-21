public class AppRepository {
    public static void main(String[] args) {
        Repository<Produit> produits = new RepositoryMemoire<>();
        Repository<Client> clients = new RepositoryMemoire<>();
        Repository<Commande> commandes = new RepositoryMemoire<>();
        produits.ajouter(new Produit(1,"Ordinateur portable",8500));
        produits.ajouter(new Produit(2,"Écran",1500));
        produits.ajouter(new Produit(3,"Clavier",250));
        System.out.println("Liste des produits");
        AffichageUtils.afficherListe(produits.trouverTous());
        System.out.println();
        clients.ajouter(new Client(1,"Ahmed","ahmed@exemple.com"));
        clients.ajouter(new Client(2,"Sara","sara@exemple.com"));
        System.out.println("Liste des clients");
        AffichageUtils.afficherListe(clients.trouverTous());
        System.out.println();
        commandes.ajouter(new Commande(1,8500));
        commandes.ajouter(new Commande(2,1750));
        System.out.println("Liste des commandes");
        AffichageUtils.afficherListe(commandes.trouverTous());
        System.out.println();
        Produit p = produits.rechercherParId(2);
        if (p != null){
            System.out.println("produit trouvé: " + p.getNom());
        } else
            System.out.println("produit introuvable");
        clients.supprimer(2);
    }
}
