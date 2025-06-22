package fr.sae.gui.worksPanels;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville;
import fr.sae.gui.ItineraireModel;

@SuppressWarnings("serial")
public class ResultatsPanel extends JPanel implements PropertyChangeListener {

	private final JLabel algoUtilisee = new JLabel("Algo utilisé : —");
	private final JLabel lblNbVilles = new JLabel("Nombre de villes : —");
	private final JLabel lblDistance = new JLabel("Distance totale : —");
	private final DefaultListModel<Ville> listModel = new DefaultListModel<>();
	private final JList<Ville> listeOrdre = new JList<>(listModel);

	public ResultatsPanel(ItineraireModel model) {
		setBackground(Color.LIGHT_GRAY);
		setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.insets = new Insets(4, 4, 4, 4);

		// lignes de résumé
		gbc.gridy = 0;
		add(algoUtilisee, gbc);
		gbc.gridy = 1;
		add(lblNbVilles, gbc);
		gbc.gridy = 2;
		add(lblDistance, gbc);
		
		// liste déroulante – on la met dans un JScrollPane
		gbc.gridy = 3;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx = 1;
		gbc.weighty = 1;
		add(new JScrollPane(listeOrdre), gbc);

		listeOrdre.setVisibleRowCount(6);
		listeOrdre.setBorder(BorderFactory.createTitledBorder("Ordre des villes"));

		// abonnement au modèle
		model.addPropertyChangeListener(this);
	}

	@Override
	public void propertyChange(PropertyChangeEvent evt) {
		if (!"itineraire".equals(evt.getPropertyName())) {
			return;
		}

		ItineraireModel src = (ItineraireModel) evt.getSource();
		TableauVilles chemin = src.getChemin();

		// Mettre à jour labels 
		algoUtilisee.setText("Algo utilsé : "+ src.getChoixAlgo());
		lblNbVilles.setText("Nombre de villes : " + chemin.getTableauVille().size());
		lblDistance.setText(String.format("Distance totale : %.2f km", src.getDistance()));

		// Mettre à jour la liste d’ordre 
		listModel.clear();
		chemin.getTableauVille().forEach(listModel::addElement);
	}
}
