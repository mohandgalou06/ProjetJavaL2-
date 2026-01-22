
package Model;

import java.util.HashSet;
import java.util.Set;
import java.util.Vector;

public class Marque {

   private String nom;	
	Vector<Modele> modeles  = new Vector(); ; 
	
	public Marque( String nom  ) {
	    this.nom = nom ;
	   }
	
public String getNom() {
   return this.nom;
}

public void getModeles() {
  for(int i = 0 ; i < modeles.size() ; i++ ) {   
      System.out.println("voici le modéle numéro" + i + "de la marque " + this.nom + modeles.get(i).getNom() ); 
  }
}


public void ajouterModele(Modele m ) {
   
    if(m.getMarque() == this.nom) { 	
       modeles.add(m);	   
	  }

}
}














