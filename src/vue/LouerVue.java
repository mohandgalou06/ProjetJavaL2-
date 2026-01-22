package vue;

 import java.awt.*;

import javax.swing.*;

import Controller.LouerClientVueCtrl;
import Controller.ajouterClientCtrl;
 

public class LouerVue extends JFrame {	
	
		JLabel title , empty ;
		JButton addClient , validation  ;
		public JTextField clientId ;
		public JTextField scooterId;
		public JTextField datedb;
		public JTextField datefn;
		JPanel choices  ;
		
		public LouerVue () {
			setPreferredSize(new Dimension(300,100));
	        this.setSize(900, 800);
	        this.setTitle("Louer un scooter");
			title = new JLabel("Louer un scooter ");
			scooterId = new JTextField();
			clientId = new JTextField();
			datefn = new JTextField();
			datedb = new JTextField();
		    addClient = new JButton("ajouter client");
		    addClient.setFocusPainted(false);
		    addClient.setBackground(Color.gray);
		    validation = new JButton("valider location");
		    validation.setBackground(Color.gray);
		    validation.setFocusPainted(false);
		    empty = new JLabel("");
		    
	    	this.getContentPane().setLayout(  new BorderLayout() );
	    	
	    	choices = new JPanel(new GridLayout(7, 2));
	    	
	    	choices.add(new JLabel("ajouter client"));
	    	choices.add(addClient);
	    	choices.add(new JLabel("ClientId"));
	    	choices.add(clientId);
	    	choices.add(new JLabel("ScooterId"));
	    	choices.add(scooterId);
	    	choices.add(new JLabel("Date debut (dd/MM/yyyy)"));
	    	choices.add(datedb);
	    	choices.add(new JLabel("Date fin ( dd/MM/yyyy)"));
	    	choices.add(datefn);
	    	choices.add(empty);
	    	choices.add(validation);
	    	
	    	this.getContentPane().add(title , BorderLayout.NORTH);
	    	this.getContentPane().add(choices);
	    	this.setLocationRelativeTo(null);
	    	
	    	LouerClientVueCtrl ctrl = new LouerClientVueCtrl(this);
 	    	addClient.addActionListener(ctrl);
 	    	validation.addActionListener(ctrl);
	    	
		}

		 
		
	
	
	

}
