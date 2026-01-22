package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import Model.CatPermis;
import Model.Client;
import Model.Parc;
import vue.ajouterClientVue;
import vue.LouerVue;
public class ajouterClientCtrl implements ActionListener {

    ajouterClientVue vueAC;
    String nom;
    String prenom;
    Vector<String> permis;
    Parc parc = Parc.getInstance();
    

    public ajouterClientCtrl(ajouterClientVue v ) {
        vueAC = v;
        permis = new Vector<>();
        
     }


    @Override
    public void actionPerformed(ActionEvent e) {
        JButton temp = null;

        if (e.getSource() instanceof JButton) {
            temp = (JButton) e.getSource();
        }
        
        
        if (temp != null && "Ajouter".equals(temp.getText())) {
            nom = vueAC.nomField.getText();
            prenom = vueAC.prenomField.getText();
            
            permis.clear();  
            if (vueAC.permisAm.isSelected()) {
                permis.add("AM");
            }
            if (vueAC.permisA1.isSelected()) {
                permis.add("A1");
            }
            if (vueAC.permisA2.isSelected()) {
                permis.add("A2");
            }
            if (vueAC.permisB.isSelected()) {
                permis.add("B");
            }
            if (vueAC.permisA.isSelected()) {
                permis.add("A");
            }

            
            if ( !nom.trim().isEmpty() &&  !prenom.trim().isEmpty()) {
               parc.ajouterClient(nom, prenom, permis);
                parc.sauvegarderClients();
                
                JOptionPane.showMessageDialog(vueAC, "Client avec l'id" +parc.getClients().getLast().getId()+" " +"ajoute avec succes !");
                
                Parc p = Parc.getInstance();
                 
                for (Client client : p.getClients()) {
                	for (CatPermis permisClient : client.get_permis()) {
						System.out.println(" " + permisClient.getNom());
					}
					System.out.println(" " + client.getNom());
					System.out.println(" " + client.getId());


                	
              
                }
             
                
                
                
            } else {
                JOptionPane.showMessageDialog(vueAC, "Veuillez remplir le nom et le prénom.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }

    }

   
}
