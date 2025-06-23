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

/**
 * {@code CarteListeners} centralise les événements liés à la carte dans
 * l’interface graphique.
 * <p>
 * Cette classe :
 * <ul>
 * <li>écoute les clics de souris pour afficher un menu contextuel,</li>
 * <li>gère les actions des boutons (ajout, suppression, génération aléatoire de
 * points, etc.),</li>
 * <li>convertit un clic en coordonnées géographiques,</li>
 * <li>et met à jour la carte et ses composants associés (liste de villes,
 * waypoints, etc.).</li>
 * </ul>
 *
 * <p>
 * Elle implémente à la fois {@link MouseAdapter} pour les événements souris et
 * {@link ActionListener} pour les boutons et menus.
 * </p>
 *
 * 
 */
public class CarteListeners extends MouseAdapter implements ActionListener {

	private final Carte carte;
	private Point lastClickPoint;
	private JPopupMenu popupMenu;

	public CarteListeners(Carte carte) {
		this.carte = carte;
		this.initPopupMenu();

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

		popupMenu.add(ajouterPoint);
	}

	/**
	 * Ajoute un point géographique à l’endroit du clic (stocké dans
	 * {@code lastClickPoint}).
	 */
	private void ajouterPointAuClic() {
		if (lastClickPoint == null)
			return;
		GeoPosition geo = carte.getMapViewer().convertPointToGeoPosition(lastClickPoint);
		carte.ajouterPoint(geo.getLatitude(), geo.getLongitude());
		lastClickPoint = null;
	}

	/**
	 * Affiche le menu contextuel au relâchement de la souris si clic droit.
	 */
	@Override
	public void mouseReleased(MouseEvent e) {
		if (e.isPopupTrigger() || SwingUtilities.isRightMouseButton(e)) {
			popupMenu.show(carte, e.getX(), e.getY());
		}
	}

	/**
	 * Enregistre la position du clic droit pour un ajout de point ultérieur.
	 */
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
		        int newId = carte.getListeVilles().getTableauVille().size() + 1;
		        ville.setId(newId);
			    carte.getWaypoints().add(new MyWayPoint(newId + "",
			            new GeoPosition(ville.getLatitude(), ville.getLongitude()), carte::confirmerSuppression));
			    try {
			        carte.getListeVilles().ajouterVille(ville);
			        // Ajout au modèle Swing dans le thread EDT
			        SwingUtilities.invokeLater(() -> VillesPanel.getModel().addElement(ville));

			        // Marquer page comme non sauvegardée car modifiée
			        if (PageTravail.isSaved()) {
			            PageTravail.setSaved(false);
			        }
			    } catch (Exception e1) {
			        JOptionPane.showMessageDialog(parent,
			            "Erreur lors de l'ajout de la ville : " + e1.getMessage(),
			            "Erreur",
			            JOptionPane.ERROR_MESSAGE);
			    }
			});
			carte.initWayPoint();
		}
	}

}
