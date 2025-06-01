package fr.sae.gui;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;

import org.jxmapviewer.JXMapViewer;
import org.jxmapviewer.OSMTileFactoryInfo;
import org.jxmapviewer.VirtualEarthTileFactoryInfo;
import org.jxmapviewer.input.PanMouseInputListener;
import org.jxmapviewer.input.ZoomMouseWheelListenerCenter;
import org.jxmapviewer.viewer.DefaultTileFactory;
import org.jxmapviewer.viewer.GeoPosition;
import org.jxmapviewer.viewer.TileFactoryInfo;

public class Carte extends JFrame {

	private JXMapViewer v;
	private JComboBox typecarte;

	public Carte() {
		this.v = new JXMapViewer();
		initComponent();
		init();
	}

	private void init() {
		TileFactoryInfo info = new OSMTileFactoryInfo();
		DefaultTileFactory tileFactory = new DefaultTileFactory(info);
		v.setTileFactory(tileFactory);
		GeoPosition geo = new GeoPosition(11.48739, 105.0147696);
		v.setAddressLocation(geo);
		v.setZoom(12);

	}

	private void comboMapTypeActionPerformed(ActionEvent e) {
		TileFactoryInfo info;
		int index = this.typecarte.getSelectedIndex();
		if (index == 0) {
			info = new OSMTileFactoryInfo();
		} else if (index == 1) {
			info = new VirtualEarthTileFactoryInfo(VirtualEarthTileFactoryInfo.MAP);
		} else if (index == 2) {
			info = new VirtualEarthTileFactoryInfo(VirtualEarthTileFactoryInfo.HYBRID);
		} else {
			info = new VirtualEarthTileFactoryInfo(VirtualEarthTileFactoryInfo.SATELLITE);
		}

		DefaultTileFactory tileFactory = new DefaultTileFactory(info);
		v.setTileFactory(tileFactory);

	}

	public static void main() {
		Carte mf = new Carte();
	}

	private void initComponent() {
	    String[] listetypecarte = {"Open Street", "Virtual Map", "Hybrid", "Satellite"};
	    this.typecarte = new JComboBox<>(listetypecarte);

	    // Listener pour le changement de type de carte
	    this.typecarte.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            comboMapTypeActionPerformed(e);
	        }
	    });

	    // Panneau principal avec BorderLayout
	    JPanel panneauprinc = new JPanel(new BorderLayout());

	    // Ajout de la combo en haut
	    panneauprinc.add(this.typecarte, BorderLayout.NORTH);

	    // Ajout de la carte au centre
	    panneauprinc.add(this.v, BorderLayout.CENTER);

	    // Ajout au frame
	    this.setLayout(new BorderLayout()); // <-- Important
	    this.add(panneauprinc, BorderLayout.CENTER); // <-- Utiliser CENTER ici
	    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    this.setSize(800, 600);
	    this.setLocationRelativeTo(null);
	    this.setVisible(true);
	}
}
