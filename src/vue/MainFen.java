package vue;
import javax.swing.*;

import Controller.louerCtrl;

import java.awt.*;
public class MainFen extends JFrame {
	
	 
			JLabel title ;
			JButton b1 , b2 ,b3 ,b4 , b5 , b6;
			JPanel buttons;
			
			
			public MainFen() {
				
				this.setTitle("Le scoot");
				this.setPreferredSize(new Dimension(1000, 1000));
				title = new JLabel("Bienvenue Le scoot");
				title.setHorizontalAlignment(SwingConstants.CENTER);
				title.setFont(new Font("Arial", Font.BOLD, 20));
				b1 = new JButton("Louer Scooter");
 				b1.setFont(new Font("Arial", Font.BOLD, 20));
				b1.setFocusPainted(false);
				b1.setBackground(Color.WHITE);
				b2 = new JButton("retourner un scooter");
 				b2.setFont(new Font("Arial", Font.BOLD, 20));
				b2.setBackground(Color.WHITE);
				b2.setFocusPainted(false);
				b3 = new JButton("etat d un scooter");
				b3.setFont(new Font("Arial", Font.BOLD, 20));
				b3.setBackground(Color.WHITE);
				b3.setFocusPainted(false);
				b4 = new JButton("etat du Parc");
				b4.setFont(new Font("Arial", Font.BOLD, 20));
				b4.setBackground(Color.WHITE);
				b4.setFocusPainted(false);
				b5 = new JButton("saisie du par du scooter");
				b5.setFont(new Font("Arial", Font.BOLD, 20));
				b5.setBackground(Color.WHITE);
				b5.setFocusPainted(false);
				b6 = new JButton("quitter programme");
				b6.setFont(new Font("Arial", Font.BOLD, 20));
				b6.setBackground(Color.WHITE);
				b6.setFocusPainted(false);
				
		         
		        
		    	this.getContentPane().setLayout(new BorderLayout() );
		    
		    	this.getContentPane().add(title , BorderLayout.NORTH );
		    	
		        buttons = new JPanel(new GridLayout(6, 1));

 		    	buttons.add(b1);
		    	buttons.add(b2);
		    	buttons.add(b3);
		    	buttons.add(b4);
		    	buttons.add(b5);
		    	buttons.add(b6);
		    	
		    	this.getContentPane().add(buttons , BorderLayout.CENTER);
		    	
		    	louerCtrl ctrl = new louerCtrl(this);
		    	b1.addActionListener(ctrl);
		    	b2.addActionListener(ctrl);
		    	b3.addActionListener(ctrl);
		    	b4.addActionListener(ctrl);
		    	b5.addActionListener(ctrl);
		    	b6.addActionListener(ctrl);
		    	 

		    	
		    	
		    	
		        
		        
				
				
				
			}
		
			
		
 
}
