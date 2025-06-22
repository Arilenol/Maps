package fr.sae.gui.carte.listeners;

import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.SwingUtilities;

import org.jxmapviewer.viewer.GeoPosition;

import fr.sae.app.Ville3D;
import fr.sae.gui.PageTravail;
import fr.sae.gui.carte.Carte;
import fr.sae.gui.carte.utils.MyWayPoint;
import fr.sae.gui.dialogs.FenetreRegionDialog;
import fr.sae.gui.worksPanels.VillesPanel;

public class CarteListeners extends MouseAdapter implements ActionListener {

	private final Carte carte;
	private Point lastClickPoint;
	private JPopupMenu popupMenu;

	public CarteListeners(Carte carte) {
		this.carte = carte;
		initPopupMenu();

		carte.getCmdAdd().addActionListener(this);
		carte.getTypecarte().addActionListener(this);
		carte.getCmdClear().addActionListener(this);
		carte.getCmdAddRandom().addActionListener(this);

		carte.getMapViewer().addMouseListener(this);
	}

	private void initPopupMenu() {
		JMenuItem ajouterPoint;
		popupMenu = new JPopupMenu();

		ajouterPoint = new JMenuItem("Ajouter point");
		ajouterPoint.addActionListener(ev -> ajouterPointAuClic());

		JMenuItem supprimerPoint = new JMenuItem("Supprimer point");

		popupMenu.add(ajouterPoint);
		popupMenu.add(supprimerPoint);
	}

	private void ajouterPointAuClic() {
		if (lastClickPoint == null)
			return;

		GeoPosition geo = carte.getMapViewer().convertPointToGeoPosition(lastClickPoint);
		carte.ajouterPoint(geo.getLatitude(), geo.getLongitude());

		lastClickPoint = null;
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		if (e.isPopupTrigger() || SwingUtilities.isRightMouseButton(e)) {

			popupMenu.show(carte, e.getX(), e.getY());
		}
	}

	@Override
	public void mousePressed(MouseEvent e) {
		if (e.isPopupTrigger() || SwingUtilities.isRightMouseButton(e)) {
			lastClickPoint = e.getPoint();
			popupMenu.show(carte, e.getX(), e.getY());
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object source = e.getSource();
		if (source == carte.getCmdAdd()) {
			carte.ajouterPointFen();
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
