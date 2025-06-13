package fr.sae.gui.carte;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.util.HashSet;
import java.util.Set;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.event.MouseInputListener;

import org.jxmapviewer.JXMapViewer;
import org.jxmapviewer.OSMTileFactoryInfo;
import org.jxmapviewer.VirtualEarthTileFactoryInfo;
import org.jxmapviewer.input.PanMouseInputListener;
import org.jxmapviewer.input.ZoomMouseWheelListenerCursor;
import org.jxmapviewer.viewer.DefaultTileFactory;
import org.jxmapviewer.viewer.GeoPosition;
import org.jxmapviewer.viewer.TileFactoryInfo;
import org.jxmapviewer.viewer.WaypointPainter;

import fr.sae.app.TableauVilles;

@SuppressWarnings("serial")
public class Carte extends JPanel {

	private final JXMapViewer v;
	private final JComboBox<String> typecarte;
	private final TableauVilles listeVilles;
	private final JButton cmdClear, cmdAdd;
	private final Set<MyWayPoint> waypoints = new HashSet<>();

	public Carte(TableauVilles tv) {
		this.listeVilles = tv;
		this.v = new JXMapViewer();
		this.typecarte = new JComboBox<>(new String[] { "Open Street", "Virtual Map", "Hybrid", "Satellite" });
		this.cmdAdd = new JButton("Ajouter point");
		this.cmdClear = new JButton("Supprimer point");

		initComponent();
		initMapViewer();
		if (testFile()) {
			JOptionPane.showMessageDialog(null,"Votre fichier a été ouvert avec succès");
		}
	}
	
	
	private boolean testFile() {
		return listeVilles.getTableauVille().isEmpty();
	}
	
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

	// === Action changement type de carte ===
	private void comboMapTypeActionPerformed(ActionEvent e) {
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

	// === Initialisation des waypoints ===
	private void initWayPoint() {
		WaypointPainter<MyWayPoint> wp = new WayPointRender();
		wp.setWaypoints(waypoints);
		v.setOverlayPainter(wp);

		for (MyWayPoint d : waypoints) {
			v.add(d.getBouton());
		}
	}

	// === Suppression des waypoints ===
	private void clearWayPoint() {
		for (MyWayPoint d : waypoints) {
			v.remove(d.getBouton());
		}
		waypoints.clear();
		initWayPoint();
	}

	// === Initialisation UI et événements ===
	private void initComponent() {
		// Action combo box
		typecarte.addActionListener(this::comboMapTypeActionPerformed);

		// Afficher liste villes
		listeVilles.getTableauVille3D().forEach(ville -> {
			waypoints.add(new MyWayPoint(ville.getId().toString(),
					new GeoPosition(ville.getLatitude(), ville.getLongitude())));
		});
		initWayPoint();

		// Action bouton Ajouter point (test fixe + villes 3D)
		cmdAdd.addActionListener(event -> {
			waypoints.add(new MyWayPoint("test 001", new GeoPosition(45.7604797, 4.6955405)));
			initWayPoint();
		});

		// Action bouton Supprimer
		cmdClear.addActionListener(event -> clearWayPoint());

		// Création layout général
		JPanel panneauPrincipal = new JPanel(new BorderLayout());

		// Panneaux pour alignement gauche/droite
		JPanel panelNorth = new JPanel(new BorderLayout());

		JPanel panelLeft = new JPanel(new FlowLayout(FlowLayout.LEFT));
		panelLeft.add(cmdAdd);
		panelLeft.add(cmdClear);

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
	
	@Override
	public Dimension getMinimumSize() {
	    return new Dimension(200, 200); 
	}
}
