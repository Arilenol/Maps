package fr.sae.gui.carte.utils;

import java.awt.Cursor;
import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.SwingConstants;

@SuppressWarnings("serial")
public class Point extends JButton {

	public Point() {
		setContentAreaFilled(false);
		setIcon(new ImageIcon(new File("src/main/resources/images/position2.png").getAbsolutePath()));
		setCursor(new Cursor(Cursor.HAND_CURSOR));

		setVerticalAlignment(SwingConstants.BOTTOM); // 👈 met l’icône en bas
		setText(null); // ou vide si tu ne veux pas de texte

		// Ne peint pas la bordure sur le bouton position
		this.setBorderPainted(false);

		// Ne peint pas l'indicateur de focus
		this.setFocusPainted(false);

		// Ne peint pas l'indicateur de focus
		this.setFocusPainted(false);

		setSize(getPreferredSize());
	}
}