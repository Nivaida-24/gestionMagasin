/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;
/**
 *
 * @author nivai_aoxplvk
 */
public class main {
    public static void main(String[] args) {
        
        Magasin magasin = new Magasin();
        //Création des produits 
        Produit p1 = new Produit(1, "Pomme",2 , 10);
        Produit p2 = new Produit(2, "Gourde",10 ,5);
        Produit p3 = new Produit(3, "Chargeur",20,7);
        
        magasin.ajouterProduit(p1);
        magasin.ajouterProduit(p2);
        magasin.ajouterProduit(p3);
        
        //Création des clients 
        Client client1 = new Client(1,"Martin","martin@gmail.com");
        Client client2 = new Client(2,"Paul","paul@gmail.com");
        Client client3 = new Client(3,"Noelle","noelle@gmail.com");
        
        magasin.afficherProduitsDisponibles();
        
        Panier panier = new Panier();
        panier.ajouterProduit(magasin.trouverProduitParNom("Pomme"));
        panier.ajouterProduit(p1);
        panier.afficherPanier();
        
        Commande commande = new Commande(1,client1,panier);
        commande.afficherDetailsCommande();
        
        
            
    }
    
}
