package fr.sae.gui.carte;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import org.jxmapviewer.viewer.DefaultWaypoint;
import org.jxmapviewer.viewer.GeoPosition;

public class MyWayPoint extends DefaultWaypoint {

	private String name;
	private JButton bouton;

	public MyWayPoint(String name, GeoPosition geo) {
		super(geo);
		this.name = name;
		this.initButton();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public JButton getBouton() {
		return bouton;
	}

	public void setBouton(JButton bouton) {
		this.bouton = bouton;
	}

	private void initButton() {
		this.bouton = new Point();
	}
}
