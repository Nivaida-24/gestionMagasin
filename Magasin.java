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
public class Magasin {
   private ArrayList<Produit> produits;
   
   //Constructeur
   public Magasin(){
       this.produits = new ArrayList<>();       
   }
   
   //Methodes
   
   public void ajouterProduit(Produit produit){
       this.produits.add(produit);       
   }
   
   public void afficherProduitsDisponibles(){
       for(int i = 0; i <produits.size(); i++){
           if(produits.get(i).getQuantite() > 0){
               produits.get(i).afficherDetails();
           }
       }
   }
   
   public Produit trouverProduitParNom(String nom){
       for(int i = 0 ; i < produits.size();i ++){
           if (produits.get(i).getNom().equals(nom)){
            return produits.get(i);
           }
       }
       return null;
   }
   
}
