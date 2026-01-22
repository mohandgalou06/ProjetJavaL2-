
package Model;
import Model.Scooter;	
import java.util.Vector;
import vue.Main;

 
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

public class Parc {

  private String nomParc;	
  private static Parc instance;
  protected Vector<Contrat> contrats = new Vector<>();
  protected static Vector<Scooter> scooters = new Vector<>();	
  protected Vector<Client> clients = new Vector<>();	
  protected Vector<Marque> marques = new Vector<>();
  private static final String SAVE_FILE = "parc_data.txt";
  private static final String CLIENTS_FILE = "clients_data.txt";
 	
  private Parc(String nomParc) { 	
    this.nomParc = nomParc;
  }	
  
  public Vector<Client> getClients() {
	    return this.clients;  
	}
	
  private Parc() {
    this.scooters = new Vector();
    this.contrats = new Vector();
    this.clients = new Vector();
    this.marques = new Vector();
    this.nomParc = "Parc de location de scooters";
    System.out.println("hello parc");

  }

  public static Parc getInstance() {
    if (instance == null) {
      instance = new Parc();
    }
    return instance;
  }

  
  
  
  public void ajouter_Scooters(Scooter sc) {
    scooters.add(sc);
  }
  
  public void ajouter_Client(Client c1) {
	    clients.add(c1);
	  }
	 
   public void ajouter_Contrat(Contrat c) {
		    contrats.add(c);
		  }
   
   public void ajouter_marque(Marque m) {
	    marques.add(m);
	}
   
  public Scooter est_existe(int id) {
    for(Scooter sc : scooters) {
      if(sc.getId() == id) {
        return sc;
      }
    }
    return null;
  }
  public Client est_existe_client(int id) {
	for(Client c : clients) {
	  if(c.getId() == id) {
		return c;
	  }
	}
	return null;
  }

  public void louer(int idScooter, int idClient, LocalDate dateDebut,   LocalDate dateFin) {
	  
	   
 	    if (dateDebut.isAfter(dateFin)) {
	        throw new IllegalArgumentException("Erreur : la date de début ne peut pas être après la date de fin.");
	    }

 	    Scooter s = est_existe(idScooter);
	    if (s == null) {
	        throw new IllegalArgumentException("Erreur : le scooter avec l'id " + idScooter + " n'existe pas.");
	    }

 	    Client c = est_existe_client(idClient);
	    if (c == null) {
	        throw new IllegalArgumentException("Erreur : le client avec l'id " + idClient + " n'existe pas.");
	    }
	    
	    if (c.get_permis().isEmpty()) {
	        throw new IllegalStateException("Erreur : le client avec l'id " + idClient + " n'a pas de permis valide.");}
	    Vector<Modele> modelesAutorisesC = new Vector<>();
	    for (CatPermis cat : c.get_permis()) {
	        
	        modelesAutorisesC = cat.getmodelesAutorises();
	         
	    }
	    
	    Boolean modeleAutorise = false;
	    Modele modeleScooter = s.getModele();
	    for (Modele m : modelesAutorisesC) {
	        if (m.getNom().equals(modeleScooter.getNom())) {
	            modeleAutorise = true;
	            break;
	        }else {
	        		throw new IllegalStateException("Erreur : le client avec l'id " + idClient + " n'a pas le permis pour conduire ce scooter.");
	        }
	          }
	    
	    
 	    if (!s.get_disponibility()) {
	        throw new IllegalStateException("Erreur : le scooter avec l'id " + idScooter + " est déjà en location.");
	    }
 	    
 	    Contrat c1 = new Contrat(dateDebut, dateFin, s, c);
	    s.set_Disponiblity(false);
	    s.add_contrat(c1);
	    c.add_contrat(c1);
	    contrats.add(c1);
	    System.out.println("Le scooter avec l'id " + idScooter + " a été loué avec succès au client avec l'id " + idClient + ".");
	    

 	}
  public void ajouterClient(String nom ,String prenom , Vector<String> permisC) {
	  	Client c = new Client(nom, prenom);
	  if(!permisC.isEmpty()) {
	for (String permis : permisC) {
	 for (CatPermis cat : Main.categories) {
		 if (cat.getNom().equals(permis)) {
			 c.Ajouterpermis(cat);
		 }
	 }
	}}
	
	clients.add(c);
	  
  }
   
  
  
 
  
  public void retournerScooterAuParc(int id, float nombreKilometres) {
      Scooter sc = est_existe(id);

      if (sc == null) {
          throw new IllegalArgumentException("Erreur : le scooter avec l'id " + id + " n'existe pas.");
      }

      if (sc.get_disponibility()) {
          throw new IllegalArgumentException("Ce scooter n'est pas en location, vous ne pouvez pas le retourner.");
      }

      sc.set_kilometrage(sc.get_kilometrage() + nombreKilometres);

      Contrat ctratsupp = null; 
      Client clientsupp = null;
      for (Client c : clients) {
          ctratsupp = c.get_contrat(id);
          if (ctratsupp != null) {
              clientsupp = c;
              break;
          }
      }

      if (clientsupp != null && ctratsupp != null) {
          clientsupp.get_contrats().remove(ctratsupp);
          contrats.remove(ctratsupp);
      }

      sc.set_Disponiblity(true);
  }

  
  
  public Vector<String> etat_scooter(int id) {
    Scooter sc = est_existe(id);
     Vector<String> etatScooter = new Vector<>();
    if(sc != null) {  
     
    	String scooterId = String.valueOf(sc.getId());
    	etatScooter.add(scooterId);
    	String scooterModele = sc.getModele().getNom();
    	etatScooter.add(scooterModele);
    	String scooterKilometrage = String.valueOf(sc.get_kilometrage());
    	etatScooter.add(scooterKilometrage);
    	String scooterDisponibility = String.valueOf(sc.get_disponibility());
    	etatScooter.add(scooterDisponibility);
    	 return etatScooter; 
    } 
	else {
		return null;
	}
    
   
  }   
  
 

  public Object[][] etat_parc_scooters() {
	 
	  Object[][] data = new Object[scooters.size()][4];
	    int i = 0;
	    for (Scooter sc : scooters) {
	        data[i][0] = sc.getId();
	        data[i][1] = sc.getModele().getNom();
	        data[i][2] = sc.get_kilometrage();
	        data[i][3] = sc.get_disponibility() ? "YES" : "NO";
	        i++;
	    }
	    return data;
            
    
  }
 
  
  
  public Object[] etat_resumé_parcScooters() {
     Object[] data = new Object[4]; 
	  int i = 0;
    int l = 0;
    int d = 0;
    float kilometrage_moyen = 0;
    float nbr_kilo = 0;
    for(Scooter sc : scooters) {
      i = i + 1;
      if(sc.get_disponibility()) {
        l = l + 1;
      } else {
        d = d + 1;
      }
      
      nbr_kilo += sc.get_kilometrage();
    }
    if (i > 0) {
      kilometrage_moyen = nbr_kilo / i;
    }
     data[0] = i ;
     data[1] = l;
     data[2] = d;
     data[3] = kilometrage_moyen;
     
     return data; 
  }
       
  
     public Object[] Tab_scooters() {
      
      Scooter[] Tab = new Scooter[scooters.size()];	 
      int i = 0 ;  
      for(Scooter sc : scooters ) {
    	 
    	   Tab[i] = sc ;
           i++ ;
      }
            
         return Tab ;
     }
  
  
    
     public void sauvegarderScooters() {
    	 try {
    	   FileWriter fileWriter = new FileWriter(SAVE_FILE);
    	   PrintWriter printWriter = new PrintWriter(fileWriter);
    	   
    	   // Enregistrer le nombre de scooters
    	   printWriter.println(scooters.size());
    	   
    	   // Enregistrer les informations de chaque scooter
    	   for(Scooter sc : scooters) {
    	     printWriter.println(sc.toString());
    	   }
    	   
    	   printWriter.close();
    	   System.out.println("Les scooters ont été sauvegardés avec succès dans " + SAVE_FILE);
    	 } catch (IOException e) {
    	   System.out.println("Erreur lors de la sauvegarde des scooters : " + e.getMessage());
    	 }
    	}     
     
     public void sauvegarderClients() {
   	  try {
   	    FileWriter fileWriter = new FileWriter(CLIENTS_FILE);
   	    PrintWriter printWriter = new PrintWriter(fileWriter);
   	    
   	    // Enregistrer le nombre de clients
   	    printWriter.println(clients.size());
   	    
   	    // Enregistrer les informations de chaque client
   	    for(Client client : clients) {
   	      printWriter.println(client.toString());
   	    }
   	    
   	    printWriter.close();
   	    System.out.println("Les clients ont été sauvegardés avec succès dans " + CLIENTS_FILE);
   	  } catch (IOException e) {
   	    System.out.println("Erreur lors de la sauvegarde des clients : " + e.getMessage());
   	  }
   	}
     
     
     
  
     public void chargerScooters() {
    	 File file = new File(SAVE_FILE);
    	 if (!file.exists()) {
    	 //  System.out.println("Aucun fichier de sauvegarde de scooters trouvé.");
    	   return;
    	 }
    	 
    	 try {
    	   BufferedReader reader = new BufferedReader(new FileReader(file));
    	   String line = reader.readLine();
    	   int nbScooters = Integer.parseInt(line);
    	   
    	   // Vider la liste actuelle de scooters
    	   scooters.clear();
    	   
    	   // Lire les informations de chaque scooter
    	   for (int i = 0; i < nbScooters; i++) {
    	     line = reader.readLine();
    	     Scooter sc = Scooter.fromString(line);
    	     scooters.add(sc);
    	   //  System.out.println("Scooter charge" + " " +  scooters.get(i).getId() +" " + scooters.get(i).getModele().getNom()+ " "+ scooters.get(i).get_disponibility());
    	   }            
    	   
    	   reader.close();
    	 //  System.out.println("Les scooters ont été chargés avec succès depuis " + SAVE_FILE);
    	 } catch (IOException | NumberFormatException e) {
    	  // System.out.println("Erreur lors du chargement des scooters : " + e.getMessage());
    	 }
    	}
  

     public void chargerClients() {
   	  File file = new File(CLIENTS_FILE);
   	  if (!file.exists()) {
   	 //   System.out.println("Aucun fichier de sauvegarde de clients trouvé.");
   	    return;
   	  }
   	  
   	  try {
   	    BufferedReader reader = new BufferedReader(new FileReader(file));
   	    String line = reader.readLine();
   	    int nbClients = Integer.parseInt(line);
   	    
   	    // Vider la liste actuelle de clients
   	    clients.clear();
   	    
   	    // Lire les informations de chaque client
   	    for (int i = 0; i < nbClients; i++) {
   	      line = reader.readLine();
   	      Client client = Client.fromString(line);;
   	      clients.add(client);
   	     // System.out.println("Client charge" + " " + clients.get(i).getNom() + " " + clients.get(i).getId());
   	    }
   	    
   	    reader.close();
   	   // System.out.println("Les clients ont été chargés avec succès depuis " + CLIENTS_FILE);
   	  } catch (IOException | NumberFormatException e) {
   	  //  System.out.println("Erreur lors du chargement des clients : " + e.getMessage());
   	  }
   	}

     
     
     
     
     
}













































































