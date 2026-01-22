package vue;

import java.awt.*;
import javax.swing.*;

import Controller.ajouterClientCtrl;

public class ajouterClientVue extends JFrame {
    private static final long serialVersionUID = 1L;
    
    public JTextField nomField;
    public JTextField prenomField;
    private JButton ajouterButton;
    public JCheckBox permisAm;
    public JCheckBox permisA1;
    public JCheckBox permisB;
    public JCheckBox permisA2;
    public JCheckBox permisA;
    public JPanel form;
    LouerVue lv; // Create an instance of louerVue

    public ajouterClientVue( LouerVue lv) {
         setTitle("Ajouter Client");
        setSize(900, 800);
        form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // spacing around components
        gbc.fill = GridBagConstraints.HORIZONTAL;

        nomField = new JTextField(15);
        prenomField = new JTextField(15);
        permisAm = new JCheckBox("AM");
        permisA1 = new JCheckBox("A1");
        permisA2 = new JCheckBox("A2");
        permisB = new JCheckBox("B");
        permisA = new JCheckBox("A");
        
        ajouterButton = new JButton("Ajouter");

        
        gbc.gridx = 0;
        gbc.gridy = 0;
        form.add(new JLabel("Nom:"), gbc);
        gbc.gridx = 1;
        form.add(nomField, gbc);

        // Row 1 - Prenom
        gbc.gridx = 0;
        gbc.gridy = 1;
        form.add(new JLabel("Prenom:"), gbc);
        gbc.gridx = 1;
        form.add(prenomField, gbc);

        // Row 2 - Permis label
        gbc.gridx = 0;
        gbc.gridy = 2;
        form.add(new JLabel("Permis:"), gbc);

        // Row 3 to 6 - Checkboxes
        gbc.gridx = 1;
        gbc.gridy = 3;
        form.add(permisAm, gbc);

        gbc.gridy = 4;
        form.add(permisA1, gbc);

        gbc.gridy = 5;
        form.add(permisA2, gbc);

        gbc.gridy = 6;
        form.add(permisB, gbc);

        gbc.gridy = 7;
        form.add(permisA, gbc);
        // Add form to center and button to south
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(form, BorderLayout.CENTER);
        getContentPane().add(ajouterButton, BorderLayout.SOUTH);
        
        ajouterClientCtrl ctrl = new ajouterClientCtrl(this );
        
        ajouterButton.addActionListener(ctrl);

      	this.setLocationRelativeTo(null);
    }

  
}
