package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import Model.Parc;
import vue.RetourScootVue;

public class retournerScooterCtrl implements ActionListener  {

	RetourScootVue vue;
	String scooterIdS;
	String kelomitrageS;
	Parc parc = Parc.getInstance();
		
	public retournerScooterCtrl(RetourScootVue v) {
		this.vue = v;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
	 
		JButton temp = null;
		if (e.getSource() instanceof JButton) {
			temp = (JButton) e.getSource();
		}
		
		 if(temp != null && "valider retour".equals(temp.getText())) {
			 scooterIdS = vue.scooterId.getText().trim();
			 kelomitrageS = vue.kilometrage.getText().trim();
			 
			 if(scooterIdS.isEmpty() || kelomitrageS.isEmpty()) {
				 vue.scooterId.setText("");
				 vue.kilometrage.setText("");
				 return;
			 }
			 
			 if(scooterIdS.matches("\\d+") && kelomitrageS.matches("\\d+")) {
				 int scooterId = Integer.parseInt(scooterIdS);
				 float kelomitrage = Float.parseFloat(kelomitrageS);
				  
				 try {
				 parc.retournerScooterAuParc(scooterId, kelomitrage);
				 parc.sauvegarderScooters();
				 } catch (Exception e1) {
					 
					 JOptionPane.showMessageDialog(vue, " " + e1.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
					 vue.scooterId.setText("");
					 vue.kilometrage.setText("");
					 return;
				 }
				 JOptionPane.showMessageDialog(vue, "Retour du scooter effectué avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
				 vue.scooterId.setText("");
				 vue.kilometrage.setText("");
			 }else {
				 JOptionPane.showMessageDialog(vue, "ID de scooter ou kilométrage non valide.", "Erreur", JOptionPane.ERROR_MESSAGE);
				 vue.scooterId.setText("");
				 vue.kilometrage.setText("");
			 }
			 
			 
		 }
		
		
	}
	
	 

}
