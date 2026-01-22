package Model;

import java.io.Serializable;
import java.util.Scanner;
import java.util.Vector;

public class Scooter implements Serializable {
  
  private static int compteur = 1;	
  private boolean disponible ;	
  private Modele modele;		
  protected int id ;	
  private float kilometrage ;	
  protected Vector<Contrat> contrats_de_scooter = new Vector<>();	
  public Scooter(boolean disponible , Modele modele ,  float kilometrage  ) {	
  	
	 this.disponible = disponible ;
     this.modele = modele;
     this.id = compteur++;
     this.kilometrage = kilometrage ; 
  }

    public int getId() {
    	
    	return id;
    }
  
   public void add_contrat(Contrat c) { 
     
     contrats_de_scooter.add(c);
   }
   
   
   public Modele getModele() {
       return this.modele ;  
   }

   
   
   public void  set_kilometrage(float nbr_kilo) {
	   this.kilometrage += nbr_kilo ;
	   
   }
   
    public boolean get_disponibility() {
   
        return this.disponible;
     }
   
   
     public float get_kilometrage() {
    	 return this.kilometrage ; 
     }
    
    
    
    public void set_Disponiblity(boolean dispo) {
        this.disponible =dispo; 
    }
   
    
    public String toString() {
        return id + ";" + modele.getNom() + ";" + kilometrage + ";" + disponible;
    }
   
    public static Scooter fromString(String ligne) {
        String[] parties = ligne.split(";");
        int id = Integer.parseInt(parties[0]);
        String nomModele = parties[1];
        float kilometrage = Float.parseFloat(parties[2]);
        boolean enLocation = Boolean.parseBoolean(parties[3]);

        Modele modele = new Modele(nomModele); 
        Scooter scooter = new Scooter(enLocation, modele, kilometrage);
        scooter.id = id; 
        return scooter;
    } 
    
    
  
}











