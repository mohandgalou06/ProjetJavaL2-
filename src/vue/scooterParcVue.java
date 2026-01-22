package vue;

import java.awt.*;

import javax.swing.*;
 
public class scooterParcVue extends JFrame {
	String[] columnNames = {"Scooter ID","Model", "KM", "DISPONIBILITY" };
	JTable table;
	JLabel title;
	 JScrollPane scrollPane;
	
	public scooterParcVue (Object[][] data) {
		setSize(900 , 800);
	    title = new JLabel("etat du scooter de parc");
	    this.getContentPane().setLayout(new BorderLayout());
	    setPreferredSize(new Dimension(500, 300));
	    
	    
	    
	   

	     table = new JTable(data, columnNames);

	     scrollPane = new JScrollPane(table);   
	    this.getContentPane().add(title, BorderLayout.NORTH);   
	    this.getContentPane().add(scrollPane, BorderLayout.CENTER);   
	    
	    
    	this.setLocationRelativeTo(null);

	}
		
}


