package Model;

import java.util.Vector;

public class Client {

    private String nom;
    private String prenom;
    private int id ;  
    private static int COMPTEUR = 1;
	private Vector<CatPermis> permis = new Vector<>(); 	
	protected Vector<Contrat> contrats = new Vector<>();	
	
	public Client( String nom , String prenom) {

	  this.nom = nom;
	  this.prenom = prenom;
	  this.id = COMPTEUR;
	  COMPTEUR++;
	}

   
      public String getNom() {
        return nom ;
      }	  
   public  void Ajouterpermis(CatPermis P ) {
        permis.add(P);
	}

   public Vector<CatPermis>  get_permis(){  
	  
	  return this.permis ;
}
   public String getPrenom() {
		return prenom ;
	  }
   	  public int getId() {
   		  
   	  		return id ;
   	  }
   	
   	  
   public void add_contrat(Contrat c) {
	    contrats.add(c);
	  }
   public Vector<Contrat> get_contrats() {
	    return contrats;
	  }
   public Contrat get_contrat(int id) {
	    for (Contrat c : contrats) {
	      if (c.get_Scooter().getId() == id) {
	        return c;
	      }
	    }
	    return null;
	  }
   
   @Override
   public String toString() {
     
     StringBuilder sb = new StringBuilder();
     sb.append(id).append(";")
       .append(nom).append(";")
       .append(prenom).append(";");
     
     
     if (!permis.isEmpty()) {
       for (int i = 0; i < permis.size(); i++) {
         sb.append(permis.get(i).getNom());
         if (i < permis.size() - 1) {
           sb.append(",");
         }
       }
     }
     
     return sb.toString();
   }

   
   
   public static Client fromString(String ligne) {
	    String[] parties = ligne.split(";");
	    int clientId = Integer.parseInt(parties[0]);
	    String nom = parties[1];
	    String prenom = parties[2];

	    Client client = new Client(nom, prenom);
	    client.id = clientId; // Forcer l'ID

	    // Charger les permis s'ils existent
	    if (parties.length > 3 && !parties[3].isEmpty()) {
	        String[] permisArray = parties[3].split(",");
	        for (String nomPermis : permisArray) {
	            CatPermis p = new CatPermis(nomPermis.trim());
	            client.Ajouterpermis(p);
	        }
	    }

	    return client;
	}
   
   
   
   
   
   
   

}







