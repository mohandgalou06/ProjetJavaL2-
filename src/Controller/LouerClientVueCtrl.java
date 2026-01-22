package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import Model.Parc;
import vue.LouerVue;
import vue.ajouterClientVue;

public class LouerClientVueCtrl implements ActionListener {

    private LouerVue vueL;
    private ajouterClientVue vueAC;
    private String clientIdS;
    private String scooterIdS;
    private String dateDebutS;
    private String dateFinS;
    int clientId;
    int scooterId;
    LocalDate dateDebut;
    LocalDate dateFin;
    

    public LouerClientVueCtrl(LouerVue v) {
        this.vueL = v;
        this.vueAC = new ajouterClientVue(vueL);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton temp = null;

        if (e.getSource() instanceof JButton) {
            temp = (JButton) e.getSource();
        }
            
            if ("ajouter client".equals(temp.getText())) {
            	
                vueAC.setVisible(true);
            
        }
            if("valider location".equals(temp.getText()) && temp!=null) {
            	
            	 
            	
            	clientIdS = vueL.clientId.getText().trim();
				scooterIdS= vueL.scooterId.getText().trim();
				
			 
				 
				   if(clientIdS.isEmpty() || scooterIdS.isEmpty()) {
				    JOptionPane.showMessageDialog(null, "  Id scooter ou client , ne peuvent pas etre vide !  .", "Input Error", JOptionPane.ERROR_MESSAGE);
				    vueL.clientId.setText("");
				    vueL.scooterId.setText("");
				    return;
				    }
			 
				   if(clientIdS.matches("\\d+") && scooterIdS.matches("\\d+")) {
				    clientId = Integer.parseInt(clientIdS);
				    scooterId = Integer.parseInt(scooterIdS);}else {
				    	
				    	JOptionPane.showMessageDialog(null, "Invalid Id scooter ou client  .", "Input Error", JOptionPane.ERROR_MESSAGE);
				    	vueL.clientId.setText("");
				    	vueL.scooterId.setText("");
				    	return;
				    }
				
				
				
				 
				    dateDebutS = vueL.datedb.getText();
				    dateFinS = vueL.datefn.getText();
				    
				    if(dateDebutS.trim().isEmpty() || dateFinS.trim().isEmpty()) {
				    	JOptionPane.showMessageDialog(null, "  Date de debut ou de fin , ne peuvent pas etre vide !  .", "Input Error", JOptionPane.ERROR_MESSAGE);
				    	vueL.datedb.setText("");
				    	vueL.datefn.setText("");
				    	return;
				    }
				    
				    
				    try {
				        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
				        dateDebut = LocalDate.parse(dateDebutS, formatter);
				        dateFin = LocalDate.parse(dateFinS, formatter);
				    } catch (DateTimeParseException ex) {
				        JOptionPane.showMessageDialog(null, "Les dates doivent être au format dd/MM/yyyy.", "Format Error", JOptionPane.ERROR_MESSAGE);
				        vueL.datedb.setText("");
				        vueL.datefn.setText("");
				        return;
				    }

				    
				    
				    if(dateDebut == null || dateFin == null) {
				    	JOptionPane.showMessageDialog(null, "  Date de debut ou de fin , ne peuvent pas etre vide !  .", "Input Error", JOptionPane.ERROR_MESSAGE);
				    	vueL.datedb.setText("");
				    	vueL.datefn.setText("");
				    	return;
				    }
				    
				    if(dateDebut.isAfter(dateFin) || dateDebut.isEqual(dateFin)	|| dateFin.isBefore(dateDebut)  || dateDebut.isBefore(LocalDate.now())) {
				    	JOptionPane.showMessageDialog(null, "  Donnez des dates valides pour la location !  .", "Input Error", JOptionPane.ERROR_MESSAGE);
				    	vueL.datedb.setText("");
				    	vueL.datefn.setText("");
				    	return;
				    }
				    
				 
			 

				try {
					Parc parc = Parc.getInstance();
				
					parc.louer(scooterId, clientId, dateDebut, dateFin);
					 parc.sauvegarderScooters();
					JOptionPane.showMessageDialog(vueAC, "Le scooter avec l'id " + scooterId + " a été loué avec succès au client avec l'id " + clientId + ".", "Success", JOptionPane.INFORMATION_MESSAGE);
					
				}catch (IllegalArgumentException ex) {
				    
				    JOptionPane.showMessageDialog(null, ex.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
				    
				} catch (IllegalStateException ex) {
				   
				    JOptionPane.showMessageDialog(null, ex.getMessage(), "State Error", JOptionPane.ERROR_MESSAGE);
			 
				} catch (Exception ex) {
				    
				    JOptionPane.showMessageDialog(null, "An unexpected error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				    
				}
				 
			 
            	
            }
        
    }
}
