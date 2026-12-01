/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;

import java.util.ArrayList;

/**
 *
 * @author nivai_aoxplvk
 */
public class Commande {
    private int idCommande;
    private Client client;
    private ArrayList<Produit> produitsCommandes;
    private float total;
    
    //Constructeur
    public Commande(int idCommande, Client client,Panier panier ){
        this.idCommande = idCommande;
        this.client = client;
        this.produitsCommandes = new ArrayList<>(panier.getProduits());
        this.total = panier.calculerTotal();
    }
    
    //Méthode 
    
    public void afficherDetailsCommande(){
        System.out.println("Commande n"+ idCommande);
        client.afficherDetails();
        for (int i = 0;i < produitsCommandes.size(); i ++){
            produitsCommandes.get(i).afficherDetails();
        }
        System.out.println("Total :"+total+ "€");
    }
    
    
    
    
}
