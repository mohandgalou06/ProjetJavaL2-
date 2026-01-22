

package vue;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Vector;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import Model.CatPermis;
import Model.Client;
import Model.Marque;
import Model.Modele;
import Model.Parc;
import Model.Scooter;

public class Main {
   public  static Vector<CatPermis> categories = new Vector<>();

	public static void main(String[] args) {
		
		 try {
	     Parc parc = Parc.getInstance(); 
	      parc.chargerScooters();
	      parc.chargerClients(); 
	      System.out.println("Clients chargés : ");
	      for (Client c : Parc.getInstance().getClients()) {
	        
	    	  System.out.println("Client chargé : " + c.getNom() + ", permis = " + c.get_permis().size());
	      }
	     
		MainFen m = new MainFen();
		m.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        m.pack();  
        m.setLocationRelativeTo(null);  
        m.setVisible(true); 
        
        
        
        Marque yamaha = new Marque("Yamaha");
        Marque honda = new Marque("Honda");
        Marque piaggio = new Marque("Piaggio");
        Marque peugeot  = new Marque("Peugeot");
        Marque vespa  = new Marque("Vespa ");
        Marque kymco  = new Marque("Kymco");
	    
        parc.ajouter_marque(yamaha);
        parc.ajouter_marque(honda);
        parc.ajouter_marque(piaggio);
        parc.ajouter_marque(peugeot);
        parc.ajouter_marque(vespa);
        parc.ajouter_marque(kymco);
        
        
        Modele nmax = new Modele("Nmax");
        Modele yamaha_mt_07 = new Modele("Yamaha MT-07"); 
        Modele  yamaha_yzf_r6 = new Modele("Yamaha YZF-R6"); 
        Modele yamaha_xmax_300 = new Modele("Yamaha XMAX 300"); 
        
        Modele honda_cbr500r = new Modele("Honda CBR500R"); 
        Modele honda_forza_350 = new Modele("Honda Forza 350");
        Modele honda_pcx_125 = new Modele("Honda PCX 125"); 
        
         
        Modele  piaggio_mp3_500 = new Modele("Piaggio MP3 500"); 
        Modele piaggio_liberty_125 = new Modele("Piaggio Liberty 125"); 
        Modele piaggio_beverly_400 = new Modele("Piaggio Beverly 400");
        
       
        
        Modele peugeot_django_125 = new Modele("Peugeot Django 125"); 
        Modele peugeot_kisbee_50 = new Modele("Peugeot Kisbee 50");
        Modele peugeot_metropolis_400 = new Modele("Peugeot Metropolis 400"); 
        
        
        
        Modele vespa_gts_300 = new Modele("Vespa GTS 300"); 
        Modele vespa_primavera_125 = new Modele("Vespa Primavera 125");
        Modele vespa_elettrica = new Modele("Vespa Elettrica"); 
        
         
        
        Modele kymco_ak_550 = new Modele("Kymco AK 550"); 
        Modele kymco_agility_125 = new Modele("Kymco Agility 125");
        Modele kymco_x_town_300 = new Modele("Kymco X-Town 300"); 
        
        
        CatPermis permisA = new CatPermis("A");
        Main.ajouterCategorie(permisA);
        CatPermis permisAM = new CatPermis("AM");
        Main.ajouterCategorie(permisAM);
        CatPermis permisA1 = new CatPermis("A1");
        Main.ajouterCategorie(permisA1);
        CatPermis permisA2= new CatPermis("A2");
        Main.ajouterCategorie(permisA2);
        CatPermis permisB = new CatPermis("B");
        Main.ajouterCategorie(permisB);
        
       
        yamaha_mt_07.setMarque("Yamaha");
        yamaha_yzf_r6.setMarque("Yamaha");
        yamaha_xmax_300.setMarque("Yamaha");
        nmax.setMarque("Yamaha");
        yamaha_mt_07.ajouterCategorie(permisA2);
        yamaha_mt_07.ajouterCategorie(permisA);

        yamaha_yzf_r6.ajouterCategorie(permisA);

        yamaha_xmax_300.ajouterCategorie(permisA2);
        yamaha_xmax_300.ajouterCategorie(permisA);
        
       
        nmax.ajouterCategorie(permisA);
        
    
        honda_cbr500r.setMarque("Honda");
        honda_forza_350.setMarque("Honda");
        honda_pcx_125.setMarque("Honda");
        honda_cbr500r.ajouterCategorie(permisA2);
        honda_cbr500r.ajouterCategorie(permisA);

        honda_forza_350.ajouterCategorie(permisA2);
        honda_forza_350.ajouterCategorie(permisA);

        honda_pcx_125.ajouterCategorie(permisA1);
        honda_pcx_125.ajouterCategorie(permisB);
        
        
        piaggio_mp3_500.setMarque("Piaggio");
        piaggio_liberty_125.setMarque("Piaggio");
        piaggio_beverly_400 .setMarque("Piaggio");
       
        piaggio_mp3_500.ajouterCategorie(permisA);

        piaggio_liberty_125.ajouterCategorie(permisA1);
        piaggio_liberty_125.ajouterCategorie(permisB);

        piaggio_beverly_400.ajouterCategorie(permisA2);
        piaggio_beverly_400.ajouterCategorie(permisA);
       
        
        
        peugeot_django_125.setMarque("Peugeot");
        peugeot_kisbee_50 .setMarque("Peugeot");
        peugeot_metropolis_400.setMarque("Peugeot");
        peugeot_django_125.ajouterCategorie(permisA1);
        peugeot_django_125.ajouterCategorie(permisB);

        peugeot_kisbee_50.ajouterCategorie(permisAM);

        peugeot_metropolis_400.ajouterCategorie(permisA);
        
        
        vespa_gts_300.setMarque("Vespa");
        vespa_primavera_125.setMarque("Vespa");
        vespa_elettrica.setMarque("Vespa");
        
        vespa_gts_300.ajouterCategorie(permisA);

        vespa_primavera_125.ajouterCategorie(permisA1);
        vespa_primavera_125.ajouterCategorie(permisB);

        vespa_elettrica.ajouterCategorie(permisA1);
        
        kymco_ak_550.setMarque("Kymco");
        kymco_agility_125.setMarque("Kymco");
        kymco_x_town_300.setMarque("Kymco");
        
        
        kymco_ak_550.ajouterCategorie(permisA);

        kymco_agility_125.ajouterCategorie(permisA1);
        kymco_agility_125.ajouterCategorie(permisB);

        kymco_x_town_300.ajouterCategorie(permisA2);
        kymco_x_town_300.ajouterCategorie(permisA);
        
        
        
        
         
        
        
       
        permisAM.ajouterModele(nmax); 
        permisAM.ajouterModele(peugeot_kisbee_50);
        
        permisA1.ajouterModele(honda_pcx_125);
        permisA1.ajouterModele(piaggio_liberty_125);
        permisA1.ajouterModele(peugeot_django_125);
        permisA1.ajouterModele(vespa_primavera_125);
        permisA1.ajouterModele(kymco_agility_125);
        permisA1.ajouterModele(vespa_elettrica);
        
        
        permisB.ajouterModele(honda_pcx_125);
        permisB.ajouterModele(piaggio_liberty_125);
        permisB.ajouterModele(peugeot_django_125);
        permisB.ajouterModele(vespa_primavera_125);
        permisB.ajouterModele(kymco_agility_125);

        permisA2.ajouterModele(yamaha_mt_07);
        permisA2.ajouterModele(honda_cbr500r);
        permisA2.ajouterModele(yamaha_xmax_300);
        permisA2.ajouterModele(honda_forza_350);
        permisA2.ajouterModele(piaggio_beverly_400);
        permisA2.ajouterModele(kymco_x_town_300);
        
        permisA.ajouterModele(yamaha_mt_07);
        permisA.ajouterModele(honda_cbr500r);
        permisA.ajouterModele(yamaha_xmax_300);
        permisA.ajouterModele(honda_forza_350);
        permisA.ajouterModele(yamaha_yzf_r6);
        permisA.ajouterModele(piaggio_mp3_500);
        permisA.ajouterModele(piaggio_beverly_400);
        permisA.ajouterModele(peugeot_metropolis_400);
        permisA.ajouterModele(vespa_gts_300);
        permisA.ajouterModele(vespa_elettrica); 
        permisA.ajouterModele(kymco_ak_550);
        permisA.ajouterModele(kymco_x_town_300);
     
        
        
       
        yamaha.ajouterModele(nmax);
        yamaha.ajouterModele(yamaha_mt_07);
        yamaha.ajouterModele(yamaha_yzf_r6);
        yamaha.ajouterModele(yamaha_xmax_300); 
        
       honda.ajouterModele(honda_cbr500r);
       honda.ajouterModele(honda_forza_350);
       honda.ajouterModele(honda_pcx_125);
        
       
       piaggio.ajouterModele(piaggio_mp3_500);
       piaggio.ajouterModele(piaggio_liberty_125);
       piaggio.ajouterModele(piaggio_beverly_400);
        
       peugeot.ajouterModele(peugeot_django_125);
       peugeot.ajouterModele(peugeot_kisbee_50);
       peugeot.ajouterModele(peugeot_metropolis_400); 
        
        
       vespa.ajouterModele(vespa_gts_300);
       vespa.ajouterModele(vespa_primavera_125);
       vespa.ajouterModele(vespa_elettrica);
        
       kymco.ajouterModele(kymco_ak_550);
       kymco.ajouterModele(kymco_agility_125);
       kymco.ajouterModele(kymco_x_town_300); 
        
        
        
        
        
        
        
        
        
    
        // les scooters :
       
       /* Scooter sc1 = new Scooter(true ,vespa_gts_300  ,  0) ;
        parc.ajouter_Scooters(sc1);	
        vespa_gts_300.ajouter_Scooter(sc1);
        // parc.etat_scooter(sc1.getId());

        Scooter sc2 = new Scooter(true , nmax , 0);
        parc.ajouter_Scooters(sc2);	
        nmax.ajouter_Scooter(sc2);
        Scooter sc3 = new Scooter(true, yamaha_mt_07, 0);
        parc.ajouter_Scooters(sc3);
        yamaha_mt_07.ajouter_Scooter(sc3);
        
        
        Scooter sc4 = new Scooter(true, kymco_ak_550, 0);
         parc.ajouter_Scooters(sc4);
         kymco_ak_550.ajouter_Scooter(sc4);
       
        */
        
      

		 } catch (Exception e) {
	          
	            JOptionPane.showMessageDialog(null, "An error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
	            e.printStackTrace(); 
        
	}
	}
    public static void ajouterCategorie(CatPermis permis) {
    	categories.add(permis);		
    }
    
    /*
     javac Model/*.java vue/*.java
     java vue.Main
    */
  
}





