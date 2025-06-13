package fr.sae.gui.carte;

import java.awt.Cursor;
import java.awt.Dimension;
import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;

public class Point extends JButton {

	public Point() {
		setContentAreaFilled(false);
		setIcon(new ImageIcon(new File("src/main/resources/images/position.png").getAbsolutePath()));
		setCursor(new Cursor(Cursor.HAND_CURSOR));
		// Ne peint pas la bordure sur le bouton position
		this.setBorderPainted(false);     
		setSize(getPreferredSize());
	}
}