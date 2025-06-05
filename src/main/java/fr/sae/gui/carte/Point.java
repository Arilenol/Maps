package fr.sae.gui.carte;

import java.awt.Cursor;
import java.awt.Dimension;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;

public class Point extends JButton {

	public Point() {
		setContentAreaFilled(false);
		setIcon(new ImageIcon(Point.class.getResource("/images/pin-removebg.png")));
		setCursor(new Cursor(Cursor.HAND_CURSOR));
		setSize(getPreferredSize());
	}
}