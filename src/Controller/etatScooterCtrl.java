package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import Model.Parc;
import vue.etatdeScoterVue;

public class etatScooterCtrl implements ActionListener  {

	etatdeScoterVue vue;
	String scooterIdS;
	Vector<String> scooterInfo;
	Parc parc = Parc.getInstance();
	
	
	public etatScooterCtrl(etatdeScoterVue v) {
		this.vue = v;
		this.scooterInfo = new Vector<>();
	}
	
 
	@Override
	public void actionPerformed(ActionEvent e) {
	    JButton temp = null;

	    if (e.getSource() instanceof JButton) {
	        temp = (JButton) e.getSource();
	    }

	    if (temp != null && "chercher".equals(temp.getText())) {

	        scooterIdS = vue.idScherch.getText().trim();
	        if (scooterIdS.trim().isEmpty()) {
	            JOptionPane.showMessageDialog(vue, "Entrez un id svp.", "Erreur", JOptionPane.ERROR_MESSAGE);
	            vue.idScherch.setText("");
	            return;
	        }
 
	        
	        if (scooterIdS.matches("\\d+")) {
	            int scooterId = Integer.parseInt(scooterIdS);
	            scooterInfo = parc.etat_scooter(scooterId);

	            if (scooterInfo != null) {
	                vue.id.setText(scooterInfo.get(0));
	                vue.modele.setText(scooterInfo.get(1));
	                vue.kilometrage.setText(scooterInfo.get(2));
	                vue.etat.setText(scooterInfo.get(3));
	            } else {
	                JOptionPane.showMessageDialog(vue, "Scooter Non trouvé.", "Erreur", JOptionPane.ERROR_MESSAGE);
	                vue.idScherch.setText("");
	            }
	        } else {
	            JOptionPane.showMessageDialog(vue, "ID de scooter non valide.", "Erreur", JOptionPane.ERROR_MESSAGE);
	            vue.idScherch.setText("");
	        }
	    }
	}

	
	

}
