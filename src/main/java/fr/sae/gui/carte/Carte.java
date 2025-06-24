package fr.sae.gui.carte;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.event.MouseInputListener;

import org.jxmapviewer.JXMapViewer;
import org.jxmapviewer.OSMTileFactoryInfo;
import org.jxmapviewer.VirtualEarthTileFactoryInfo;
import org.jxmapviewer.input.PanMouseInputListener;
import org.jxmapviewer.input.ZoomMouseWheelListenerCursor;
import org.jxmapviewer.painter.CompoundPainter;
import org.jxmapviewer.viewer.DefaultTileFactory;
import org.jxmapviewer.viewer.GeoPosition;
import org.jxmapviewer.viewer.TileFactoryInfo;
import org.jxmapviewer.viewer.WaypointPainter;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville3D;
import fr.sae.gui.PageTravail;
import fr.sae.gui.PlanItineraire;
import fr.sae.gui.carte.listeners.CarteListeners;
import fr.sae.gui.carte.utils.MyWayPoint;
import fr.sae.gui.carte.utils.RoutePainter;
import fr.sae.gui.carte.utils.WayPointRender;
import fr.sae.gui.dialogs.AjouterPointDialog;
import fr.sae.gui.dialogs.SupprimerPointDialog;
import fr.sae.gui.worksPanels.VillesPanel;

@SuppressWarnings("serial")
public class Carte extends JPanel implements PlanItineraire {

	private static final String ERREUR = "Erreur"; 

	private final JXMapViewer v;
	private final JComboBox<String> typecarte;
	private final transient TableauVilles listeVilles;
	private final JButton cmdClear;
	private final JButton cmdAdd;
	private final JButton cmdAddRandom;
	private final Set<MyWayPoint> waypoints = new HashSet<>();

	public Carte(TableauVilles tv) {
		this.listeVilles = tv;
		this.v = new JXMapViewer();
		this.typecarte = new JComboBox<>(new String[] { "Open Street", "Virtual Map", "Hybrid", "Satellite" });
		this.cmdAdd = new JButton("Ajouter point");
		this.cmdClear = new JButton("Supprimer point");
		this.cmdAddRandom = new JButton("Ajouter un point aléatoire");

		initComponent();
		initMapViewer();
		if (testFile()) {
			JOptionPane.showMessageDialog(null, "Votre fichier a été ouvert avec succès");
		}
		new CarteListeners(this);
	}

	/**
	 * Vérifie si la liste des villes est vide.
	 *
	 * @return true si la liste est vide, false sinon
	 */
	protected boolean testFile() {
		return listeVilles.getTableauVille().isEmpty();
	}

	/**
	 * Définit la position géographique (latitude, longitude) sur la carte.
	 *
	 * @param x latitude de la position
	 * @param y longitude de la position
	 */
	public void setGeoPosition(double x, double y) {
		GeoPosition geo = new GeoPosition(x, y);
		v.setAddressLocation(geo);
	}

	// === Initialisation carte ===
	private void initMapViewer() {
		TileFactoryInfo info = new OSMTileFactoryInfo();
		DefaultTileFactory tileFactory = new DefaultTileFactory(info);
		v.setTileFactory(tileFactory);

		// Positionnement sur Lyon
		GeoPosition geo = new GeoPosition(45.7604797, 4.6955405);
		v.setAddressLocation(geo);
		v.setZoom(12);

		// Listeners pour navigation
		MouseInputListener pan = new PanMouseInputListener(v);
		v.addMouseListener(pan);
		v.addMouseMotionListener(pan);
		v.addMouseWheelListener(new ZoomMouseWheelListenerCursor(v));
	}

	// === Initialisation UI et événements ===
	private void initComponent() {
		// Afficher liste villes
		listeVilles.getTableauVille3D().forEach(ville -> waypoints.add(
				new MyWayPoint(ville.getId().toString(), new GeoPosition(ville.getLatitude(), ville.getLongitude()), this::confirmerSuppression)));
		initWayPoint();

		// Création layout général
		JPanel panneauPrincipal = new JPanel(new BorderLayout());

		// Panneaux pour alignement gauche/droite
		JPanel panelNorth = new JPanel(new BorderLayout());

		JPanel panelLeft = new JPanel(new FlowLayout(FlowLayout.LEFT));
		panelLeft.add(cmdAdd);
		panelLeft.add(cmdClear);
		panelLeft.add(cmdAddRandom);

		JPanel panelRight = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		panelRight.add(typecarte);

		panelNorth.add(panelLeft, BorderLayout.WEST);
		panelNorth.add(panelRight, BorderLayout.EAST);

		// Ajout au panneau principal
		panneauPrincipal.add(panelNorth, BorderLayout.NORTH);
		panneauPrincipal.add(v, BorderLayout.CENTER);

		// Ajout au JFrame
		this.setLayout(new BorderLayout());
		this.add(panneauPrincipal, BorderLayout.CENTER);
		this.setVisible(true);
	}

	/**
	 * Ouvre une boîte de dialogue pour ajouter manuellement un point (ville) à la carte.
	 * Si l'utilisateur confirme, la ville est ajoutée à la liste et affichée comme waypoint.
	 */
	public void ajouterPointFen() {

		JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(this);
		AjouterPointDialog dialog = new AjouterPointDialog(parent, true);

		dialog.setLocationRelativeTo(this);
		dialog.setVisible(true);

		if (!dialog.isConfirmed()) {
			return;
		}

		Integer id = null;
		if (this.listeVilles.getTableauVille().isEmpty()) {
			id = 1;
		} else {
			id = this.listeVilles.getTableauVille3D().getLast().getId() + 1;
		}

		double latitude = dialog.getLatSaisi();
		double longitude = dialog.getLongSaisi();

		if (!Double.isNaN(latitude) && !Double.isNaN(longitude)) {
			waypoints.add(new MyWayPoint(id.toString(), new GeoPosition(latitude, longitude), this::confirmerSuppression));
			Ville3D nouv = new Ville3D(id, latitude, longitude);
			try {
				this.listeVilles.ajouterVille(nouv);
				VillesPanel.getModel().addElement(nouv);
				if (!PageTravail.isSaved()) {
					PageTravail.setSaved(true);
				}
			} catch (Exception e) {
				JOptionPane.showMessageDialog(parent, ERREUR, ERREUR, JOptionPane.ERROR_MESSAGE);
			}

		}

		initWayPoint();
	}

	/**
	 * Supprime les points sélectionnés par l'utilisateur via une boîte de dialogue.
	 * Met à jour la carte et la liste des villes en conséquence.
	 */
	public void supprimerPoint() {

		JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(this);
		SupprimerPointDialog dlg = new SupprimerPointDialog(parent, this.listeVilles);
		dlg.setVisible(true);

		ArrayList<Integer> elemASuppr = (ArrayList<Integer>) dlg.getRemainingPoints();
		elemASuppr.forEach(element -> {
			this.listeVilles.supprimerVille(element);
			VillesPanel.supprElementID(element);
		});

		if (!elemASuppr.isEmpty() && !PageTravail.isSaved()) {
			PageTravail.setSaved(true);
		}

		Iterator<MyWayPoint> it = waypoints.iterator();
		while (it.hasNext()) {
			MyWayPoint point = it.next();
			elemASuppr.forEach(elem -> {
				if (point.getName().equals(elem.toString())) {
					v.remove(point.getBouton());
					// suppression sûre pendant l’itération
					it.remove();
				}
			});
		}

		initWayPoint();
	}

	/**
	 * Trace un itinéraire en reliant les points présents dans la liste des villes.
	 *
	 * @param villes liste des villes à relier pour former l'itinéraire
	 */
	@Override
	public void tracerItineraire(TableauVilles villes) {
		// Pas de ligne si moins de deux points
		if (villes == null || villes.getTableauVille3D().size() < 2) {
			return;
		}

		// Painter pour la trace
		RoutePainter routePainter = new RoutePainter(villes);

		// painter pour les waypoints déjà utilisés dans initWayPoint()
		WaypointPainter<MyWayPoint> wpPainter = new WayPointRender();
		wpPainter.setWaypoints(waypoints);

		// Superposition : waypoints + ligne
		@SuppressWarnings("unchecked")
		CompoundPainter<JXMapViewer> compound = new CompoundPainter<>(wpPainter, routePainter);
		v.setOverlayPainter(compound);

		// on force le rafraîchissement car painter
		v.repaint();
	}

	/**
	 * Initialise les waypoints sur la carte à partir de la liste actuelle des points.
	 * Efface et réaffiche tous les boutons de waypoints.
	 */
	public void initWayPoint() {
		WaypointPainter<MyWayPoint> wp = new WayPointRender();
		wp.setWaypoints(waypoints);
		v.setOverlayPainter(wp);

		for (MyWayPoint d : waypoints) {
			v.add(d.getBouton());
		}
	}
	

	public void confirmerSuppression(MyWayPoint wp) {
	    int rep = JOptionPane.showConfirmDialog(
	            this,
	            "Voulez-vous supprimer ce point ?",
	            "Suppression",
	            JOptionPane.YES_NO_OPTION);

	    if (rep == JOptionPane.YES_OPTION) {
	        // Retire le bouton de la carte
	        v.remove(wp.getBouton());
	        
	        // Retire le waypoint de l’ensemble
	        waypoints.remove(wp);

	        // Supprime la ville de la liste (conserve l’ID dans le name)
	        Integer id = Integer.parseInt(wp.getName());
	        listeVilles.supprimerVille(id);
	        VillesPanel.supprElementID(id);
	        if (!PageTravail.isSaved()) {
	        	PageTravail.setSaved(true);
	        }
	        // Rafraîchit l’overlay
	        initWayPoint();
	    }

	}

	/**
	 * Ajoute un nouveau point sur la carte à partir de coordonnées géographiques.
	 *
	 * @param latitude latitude du nouveau point
	 * @param longitude longitude du nouveau point
	 */
	public void ajouterPoint(double latitude, double longitude) {
		Integer id;
		if (listeVilles.getTableauVille().isEmpty()) {
			id = 1;
		} else {
			id = listeVilles.getTableauVille3D().getLast().getId() + 1;
		}

		// Créer le nouveau waypoint
		MyWayPoint newWaypoint = new MyWayPoint(id.toString(), new GeoPosition(latitude, longitude), this::confirmerSuppression);
		waypoints.add(newWaypoint);

		Ville3D nouv = new Ville3D(id, (Math.round(latitude*100.0))/100.0, (Math.round(longitude*100.0))/100.0);
		try {
			// Ajouter à la liste des villes
			listeVilles.ajouterVille(nouv);
			// Ajouter au modèle 
			VillesPanel.getModel().addElement(nouv);

			// Marquer le document comme modifié
			if (!PageTravail.isSaved()) {
				PageTravail.setSaved(true);
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout du point", ERREUR, JOptionPane.ERROR_MESSAGE);
			return;
		}

		// Mettre à jour les waypoints affichés
		initWayPoint();
	}

	/**
	 * Met à jour le type de carte affiché (ex: satellite, terrain, OSM...).
	 * Dépend de l’élément sélectionné dans un composant JComboBox.
	 */
	public void comboMapTypeActionPerformed() {
		DefaultTileFactory tileFactory = new DefaultTileFactory(newTileFactoryInfo());
		v.setTileFactory(tileFactory);
	}

	private TileFactoryInfo newTileFactoryInfo() {
		return switch (typecarte.getSelectedIndex()) {
		case 0 -> new OSMTileFactoryInfo();
		case 1 -> new VirtualEarthTileFactoryInfo(VirtualEarthTileFactoryInfo.MAP);
		case 2 -> new VirtualEarthTileFactoryInfo(VirtualEarthTileFactoryInfo.HYBRID);
		default -> new VirtualEarthTileFactoryInfo(VirtualEarthTileFactoryInfo.SATELLITE);
		};
	}

	public JXMapViewer getMapViewer() {
		return v;
	}

	public JComboBox<String> getTypecarte() {
		return typecarte;
	}

	public TableauVilles getListeVilles() {
		return listeVilles;
	}

	public JButton getCmdClear() {
		return cmdClear;
	}

	public JButton getCmdAdd() {
		return cmdAdd;
	}

	public Set<MyWayPoint> getWaypoints() {
		return waypoints;
	}

	public JButton getCmdAddRandom() {
		return cmdAddRandom;
	}
}
