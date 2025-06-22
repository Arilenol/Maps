package fr.sae.gui.worksPanels.utils;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JButton;

@SuppressWarnings("serial")
public class OvalBouton extends JButton {

	// largeur, hauteur, on veut une taille fixe pour tous les boutons
	private static final Dimension FIXED_SIZE = new Dimension(200, 50);
	// largeur des angles
	private static final int ARC_RADIUS = 40; 

	public OvalBouton(String text) {
		super(text);
		setForeground(Color.WHITE);
		setOpaque(false);
		setContentAreaFilled(false);
		setBorderPainted(false);
		setFocusPainted(false);
		setFont(new Font("SansSerif", Font.BOLD, 15));
		setPreferredSize(FIXED_SIZE);
		setMinimumSize(FIXED_SIZE);
		setMaximumSize(FIXED_SIZE);
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g;

		// Antialiasing pour des bords lisses
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		// Fond rouge couleur site Agence Mobilité
		g2.setColor(new Color(0xD44239));
		g2.fillRoundRect(0, 0, getWidth(), getHeight(), ARC_RADIUS, ARC_RADIUS);

		// Dessin du texte
		super.paintComponent(g2);
		g2.dispose();
	}

	@Override
	public void paintBorder(Graphics g) {
		// rien, on veut pas de bord 
	}
}
