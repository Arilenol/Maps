package fr.sae.gui;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.List;

import javax.swing.JComponent;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville2D;

@SuppressWarnings("serial")
public class PlanEuclidien extends JComponent {

	private TableauVilles listeville;

	public PlanEuclidien(TableauVilles arrayofcity) {
		this.listeville = arrayofcity;
		this.setPreferredSize(new Dimension(30,30));
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g); // à ne pas oublier pour effacer le fond

		Graphics2D g2 = (Graphics2D) g;
		g2.setColor(Color.RED);
		g2.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

		// Initialisation des min/max
		List<Ville2D> villes2D = listeville.getTableauVille2D();
		Ville2D miniX = villes2D.get(0);
		Ville2D miniY = villes2D.get(0);
		Ville2D maxX = villes2D.get(0);
		Ville2D maxY = villes2D.get(0);

		// Recherche des extrêmes
		for (Ville2D ville2D : villes2D) {
			if (ville2D.getX() < miniX.getX())
				miniX = ville2D;
			if (ville2D.getX() > maxX.getX())
				maxX = ville2D;
			if (ville2D.getY() < miniY.getY())
				miniY = ville2D;
			if (ville2D.getY() > maxY.getY())
				maxY = ville2D;

		}
		
//		System.out.println(this.getWidth());
		double coefX = maxX.getX()/this.getWidth();
		double coefY = maxY.getY()/this.getHeight();
		for (Ville2D ville : villes2D) {
			g2.drawOval((int) (ville.getX()/coefX), (int) (ville.getY()/coefY), 5, 5);
		}

		// Tracer l'axe X (horizontal)
		

		g2.drawLine( 0, this.getHeight()-10, (int) (maxX.getX()/coefX), this.getHeight()-10);

		// Tracer l'axe Y (vertical)
		g2.drawLine(10, 0, 10, (int) (maxY.getY()/coefY));
	}

}
