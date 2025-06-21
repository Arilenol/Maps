package fr.sae.gui.carte.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import org.jxmapviewer.viewer.GeoPosition;

import fr.sae.app.Ville3D;
import fr.sae.gui.PageTravail;
import fr.sae.gui.carte.Carte;
import fr.sae.gui.carte.utils.MyWayPoint;
import fr.sae.gui.dialogs.FenetreRegionDialog;
import fr.sae.gui.worksPanels.VillesPanel;

public class CarteListeners implements ActionListener {

	private final Carte carte;

	public CarteListeners(Carte carte) {
		this.carte = carte;
		carte.getCmdAdd().addActionListener(this);
		carte.getTypecarte().addActionListener(this);
		carte.getCmdClear().addActionListener(this);
		carte.getCmdAddRandom().addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object source = e.getSource();
		if (source == carte.getCmdAdd()) {
			carte.ajouterPoint();
		} else if (source == carte.getCmdClear()) {
			carte.supprimerPoint();
		} else if (source == carte.getTypecarte()) {
			carte.comboMapTypeActionPerformed();
		} else if (source == carte.getCmdAddRandom()) {
			JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(carte);
			FenetreRegionDialog md = new FenetreRegionDialog(parent);
			md.setVisible(true);
			ArrayList<Ville3D> result = (ArrayList<Ville3D>) md.getResult();
			result.forEach(ville -> {
				carte.getWaypoints().add(new MyWayPoint(ville.getId().toString(),
						new GeoPosition(ville.getLatitude(), ville.getLongitude())));
				try {
					ville.setId(carte.getListeVilles().getTableauVille().size() + 1);
					carte.getListeVilles().ajouterVille(ville);
					VillesPanel.getModel().addElement(ville);
					if (!PageTravail.isSaved()) {
						PageTravail.setSaved(true);
					}
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(parent, "Erreur", "Erreur", JOptionPane.ERROR_MESSAGE);
				}
				carte.initWayPoint();
			});
		}
	}

}
