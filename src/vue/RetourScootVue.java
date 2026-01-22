

package vue;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.*;

import Controller.retournerScooterCtrl;

public class RetourScootVue extends JFrame {
    JLabel title, empty;
    JButton validation;
    public JTextField scooterId;
    public JTextField kilometrage;
    JPanel choices;

    public RetourScootVue() {
        setSize(900, 800);
        this.setTitle("retourner un scooter");
        scooterId = new JTextField();
        kilometrage = new JTextField();
        validation = new JButton("valider retour");
        validation.setFocusPainted(false);
        validation.setBackground(Color.gray);
        empty = new JLabel("");

        this.getContentPane().setLayout(new BorderLayout());

        choices = new JPanel(new GridLayout(3, 2));

        choices.add(new JLabel("Scooter Id"));
        choices.add(scooterId);

        choices.add(new JLabel("Kilométrage"));
        choices.add(kilometrage);

        choices.add(empty);
        choices.add(validation);

        this.getContentPane().add(choices);

        this.setLocationRelativeTo(null);

        retournerScooterCtrl ctrl = new retournerScooterCtrl(this);
        validation.addActionListener(ctrl);

         this.setVisible(true);
    
}
}  



