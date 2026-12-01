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
public class Panier {
    private ArrayList<Produit> produits;
    
    //Constructeur 
    public Panier(){
        this.produits =new ArrayList<>();
    };
    
    //Méthodes
    public void ajouterProduit(Produit produit){
        this.produits.add(produit);
    };
    
    public void supprimerProduit(Produit produit){
        this.produits.remove(produit);
    }
    
    public void afficherPanier(){
        for (int i = 0; i > produits.size(); i++ ){
            produits.get(i).afficherDetails();
        }
    }
    
    public float calculerTotal(){
        float total = 0;
        for(int i = 0;i < produits.size();i++){
            total = total + produits.get(i).getPrix();
        }
    return total;
    }
    
    public ArrayList<Produit> getProduits(){
        return produits;
    }
    
    
    
    
    
}
