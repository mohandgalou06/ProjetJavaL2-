package vue;

import java.awt.*;
import javax.swing.*;

import Controller.etatScooterCtrl;

public class etatdeScoterVue extends JFrame {

	JLabel title , empty ;
	public JLabel modele;
	public JLabel id;
	public JLabel kilometrage;
	public JLabel etat;
	public JTextField idScherch;
	JButton cherchBtn; 
	JPanel choices, barCherch , form;
 
	
	public etatdeScoterVue () {
		setSize(900 , 800);
		setPreferredSize(new Dimension(400 ,200));
		title = new JLabel(" ");
		modele = new JLabel(" ");
		id = new JLabel(" ");
		kilometrage = new JLabel(" ");
		etat = new JLabel(" ");
		
		
		idScherch = new JTextField();
		cherchBtn = new JButton("chercher");
		cherchBtn.setFocusPainted(false);
		cherchBtn.setBackground(Color.gray);
		
    	this.getContentPane().setLayout(  new BorderLayout() );
    	barCherch = new JPanel(new FlowLayout());
    	barCherch.add(new JLabel("Numéro d ID"));
    	idScherch.setPreferredSize(new Dimension(100, 25));   
    	barCherch.add(idScherch);
    	barCherch.add(cherchBtn);
    	
    	choices = new JPanel(new GridLayout(4, 2));
    	
    	choices.add(new JLabel("Modele"));
    	choices.add(modele);
    	choices.add(new JLabel("ID"));
    	choices.add(id);
    	choices.add(new JLabel("Kilometrage"));
    	choices.add(kilometrage);
    	choices.add(new JLabel("La disponibilité"));
    	choices.add(etat);
    	
    	form = new JPanel(new BorderLayout());
    	
    	form.add(barCherch , BorderLayout.NORTH);
    	form.add(choices, BorderLayout.CENTER);
    	
    	this.getContentPane().add(form , BorderLayout.CENTER);
    	this.getContentPane().add(title, BorderLayout.NORTH);
    	
    	this.setLocationRelativeTo(null);

     	
    	
    	etatScooterCtrl ctrl = new etatScooterCtrl(this);
    	cherchBtn.addActionListener(ctrl);


    	



		

		
		
		
		
	}
	
	
	
	
	
	
}
