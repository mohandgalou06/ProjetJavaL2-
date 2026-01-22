 package Model;
import java.util.Vector;
import java.util.Set;

public class CatPermis {

 private String nom; 	
 private Vector<Modele> modelesAutorises  = new Vector<>();	
 	
  public CatPermis( String nom ) {	
 		this.nom = nom ;
 		
 		 
 	
         
 		
  }
	
 
  
  
  
  public String getNom() { 
	 return this.nom;
  }
	
	 public   Vector<Modele> getmodelesAutorises() {
	   
		 	 return this.modelesAutorises ;
	
	 }
	
  	
    public  void ajouterModele(Modele m) { 
      modelesAutorises.add(m);
       
    }
    

    
   
    
}
  




























