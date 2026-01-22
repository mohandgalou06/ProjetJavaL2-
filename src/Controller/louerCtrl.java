package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import vue.LouerVue;

import vue.MainFen;
import vue.RetourScootVue;
import vue.etatdeScoterVue;
import vue.saisieDuParcVue;
import vue.scooterParcVue;
import Model.Parc;
public class louerCtrl implements ActionListener  {
	
	MainFen vue;
	LouerVue vueL;
	RetourScootVue vueR;
	etatdeScoterVue vueE;
	saisieDuParcVue vueS;
	
	Parc parc = Parc.getInstance();
	
	 
	public louerCtrl(MainFen v) {
		this.vue = v;
		
	 
	}


	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		JButton temp = null;
		if(e.getSource() instanceof JButton) {
			temp = (JButton) e.getSource();
		}
		if (temp.getText().equals("Louer Scooter")) {
			vueL = new LouerVue();
			vueL.setVisible(true);
		}
		if (temp.getText().equals("retourner un scooter")) {
			vueR = new RetourScootVue( );
			vueR.setVisible(true);
		}
		if (temp.getText().equals("etat d un scooter")) {
			vueE = new etatdeScoterVue( );	
			vueE.setVisible(true);
		}
		if (temp.getText().equals("etat du Parc")) {
			scooterParcVue vueSP = new scooterParcVue(parc.etat_parc_scooters());
			vueSP.setVisible(true);
		}
		if (temp.getText().equals("saisie du par du scooter")) {
			vueS = new saisieDuParcVue(parc.etat_resumé_parcScooters() , parc.Tab_scooters() );
			vueS.setVisible(true);
			
		}
		if (temp.getText().equals("quitter programme")) {
			parc.sauvegarderScooters();
			vue.dispose();
		}
		
	}
	
	 

}
