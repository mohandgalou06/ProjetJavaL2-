

package vue;

import Model.Scooter;
import java.awt.*;
import java.util.Vector;
import javax.swing.*;

public class saisieDuParcVue extends JFrame {
	JLabel nbrScoot;
	JLabel scootLoc;
	JLabel scootDisp;
	JLabel kilometrage_moyen;
	JLabel title;
	JPanel infoPanel;
	JTable tableDispo, tableLoca;
	JScrollPane scrollPaneDispo, scrollPaneEnloc;

	public saisieDuParcVue(Object[] data, Object[] Tab) {
		setTitle("État du parc de scooters");
		setSize(900, 800);
		setPreferredSize(new Dimension(900, 800));
		setLayout(new BorderLayout(10, 10));

		// Haut : Titre
		title = new JLabel("État du parc de scooters", SwingConstants.CENTER);
		title.setFont(new Font("Arial", Font.BOLD, 18));
		add(title, BorderLayout.NORTH);

		// Centre : Informations générales
		nbrScoot = new JLabel(data[0].toString());
		scootDisp = new JLabel(data[1].toString());
		scootLoc = new JLabel(data[2].toString());
		kilometrage_moyen = new JLabel(data[3].toString());

		infoPanel = new JPanel(new GridLayout(4, 2, 10, 10));
		infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

		infoPanel.add(new JLabel("Nombre total de scooters :"));
		infoPanel.add(nbrScoot);
		infoPanel.add(new JLabel("Scooters disponibles :"));
		infoPanel.add(scootDisp);
		infoPanel.add(new JLabel("Scooters en location :"));
		infoPanel.add(scootLoc);
		infoPanel.add(new JLabel("Kilométrage moyen :"));
		infoPanel.add(kilometrage_moyen);

		add(infoPanel, BorderLayout.CENTER);

		// Bas : deux tableaux côte à côte
		String[] columnNames1 = { "Scooters disponibles" };
		String[] columnNames2 = { "Scooters en location" };

		Vector<Object[]> dispoData = new Vector<>();
		Vector<Object[]> locaData = new Vector<>();

		for (Object obj : Tab) {
			if (obj instanceof Scooter sc) {
				Object[] row = { sc.getId() };
				if (sc.get_disponibility()) {
					dispoData.add(row);
				} else {
					locaData.add(row);
				}
			}
		}

		Object[][] data1 = dispoData.toArray(new Object[0][]);
		Object[][] data2 = locaData.toArray(new Object[0][]);

		tableDispo = new JTable(data1, columnNames1);
		tableLoca = new JTable(data2, columnNames2);

		scrollPaneDispo = new JScrollPane(tableDispo);
		scrollPaneEnloc = new JScrollPane(tableLoca);

		JPanel tablesPanel = new JPanel(new GridLayout(1, 2, 10, 0));
		tablesPanel.setBorder(BorderFactory.createTitledBorder("Liste des scooters"));

		tablesPanel.add(scrollPaneDispo);
		tablesPanel.add(scrollPaneEnloc);

		add(tablesPanel, BorderLayout.SOUTH);

		setLocationRelativeTo(null);
		pack();
	}
}