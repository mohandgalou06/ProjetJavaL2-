package Model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.Vector;

public class Contrat implements Serializable { 
  private static int compteur = 1;	
  private int NumContrat;	
  private LocalDate datedeb;  
  private LocalDate dateFin; 
   private Client client;
  private Scooter scooter;
 	
  public Contrat(LocalDate datedeb, LocalDate dateFin,  Scooter scooter, Client client) {
    this.NumContrat = compteur++; 
    this.datedeb = datedeb;
    this.dateFin = dateFin;
     this.scooter = scooter;
    this.client = client;
     
    if(dateFin.isAfter(datedeb)) { 
      this.datedeb = datedeb;    
      this.dateFin = dateFin;
    } else { 
      throw new IllegalArgumentException("La date de fin doit être postérieure à la date de début.");
    }
  }
  
  
  public Contrat(int numContrat, LocalDate datedeb, LocalDate dateFin,   Scooter scooter, Client client, boolean estTermine) {
    this.NumContrat = numContrat; 
    this.datedeb = datedeb;
    this.dateFin = dateFin;
     
    this.scooter = scooter;
    this.client = client;
     
    
    if (numContrat >= compteur) {
      compteur = numContrat + 1;
    }
  }
  
   
  
  public Scooter get_Scooter() {
    return this.scooter;	
  }
  
 
 
  
  
  public static Contrat fromString(String ligne, Vector<Scooter> scooters, Vector<Client> clients) {
    String[] parties = ligne.split(";");
    
    int numContrat = Integer.parseInt(parties[0]);
    LocalDate dateDebut = LocalDate.parse(parties[1]);
    LocalDate dateFin = LocalDate.parse(parties[2]);
    float kilometrageInitial = Float.parseFloat(parties[3]);
    int idScooter = Integer.parseInt(parties[4]);
    String nomClient = parties[5];
    boolean estTermine = Boolean.parseBoolean(parties[6]);
    
    
    Scooter scooter = null;
    for (Scooter sc : scooters) {
      if (sc.getId() == idScooter) {
        scooter = sc;
        break;
      }
    }
    
    
    Client client = null;
    for (Client c : clients) {
      if (c.getNom().equals(nomClient)) {
        client = c;
        break;
      }
    }
    
   
    if (scooter == null || client == null) {
      throw new IllegalArgumentException("Impossible de restaurer le contrat : références manquantes");
    }
    
    return new Contrat(numContrat, dateDebut, dateFin,  scooter, client, estTermine);
  }
}