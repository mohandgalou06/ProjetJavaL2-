package Model;

import java.util.HashSet;
import java.util.Set;
import java.util.Vector;



public class Modele {
    private String marque;
    private String nom;
    private Vector<CatPermis> categoriesAutorises = new Vector<>();;
    private Vector<Scooter> scooters = new Vector<>();;
        
        
    
    
    public void ajouter_Scooter( Scooter s ){
       scooters.add(s);
     }
    
    public Modele(String nom) {
        this.nom = nom;   
    }

   

    public String getNom() {
        return this.nom;
    }

    public String getMarque() {
        return this.marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public Vector<CatPermis> getCategoriesAutorises() {
         for (CatPermis c : categoriesAutorises) {
            System.out.println("- " + c.getNom());
        }
          return categoriesAutorises ;
    }

    public void ajouterCategorie(CatPermis c) {
        categoriesAutorises.add(c);
    }
}
























