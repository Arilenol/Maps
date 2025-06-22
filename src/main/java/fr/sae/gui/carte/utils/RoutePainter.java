package fr.sae.gui.carte.utils;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.Point2D;

import org.jxmapviewer.JXMapViewer;
import org.jxmapviewer.painter.Painter;
import org.jxmapviewer.viewer.GeoPosition;

import fr.sae.app.GeoUtils;
import fr.sae.app.TableauVilles;
import fr.sae.app.Ville3D;

public class RoutePainter implements Painter<JXMapViewer> {

	private final TableauVilles chemin;

	public RoutePainter(TableauVilles track) {
		this.chemin = track;
	}

	@Override
	public void paint(Graphics2D g, JXMapViewer map, int w, int h) {
		if (chemin == null || chemin.getTableauVille3D().size() < 2)
			return;

		Graphics2D g2d = (Graphics2D) g.create();
		// Antialising, bord lisse
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		// Style de la ligne
		g2d.setColor(Color.BLUE);
		g2d.setStroke(new BasicStroke(2f));

		Rectangle viewport = map.getViewportBounds();
		g2d.translate(-viewport.x, -viewport.y);

		// mémorise le départ pour fermer le cycle
		Point2D firstPixel = null;
		Ville3D firstVille = null;

		Point2D prevPixel = null;
		Ville3D prevVille = null;

		for (Ville3D ville : chemin.getTableauVille3D()) {
			GeoPosition gp = new GeoPosition(ville.getLatitude(), ville.getLongitude());
			Point2D pixel = map.getTileFactory().geoToPixel(gp, map.getZoom());

			// Mémorise le tout premier point
			if (firstPixel == null) {
				firstPixel = pixel;
				firstVille = ville;
			}

			// Trace le segment depuis le précédent
			if (prevPixel != null) {
				drawSegment(g2d, prevPixel, pixel, prevVille, ville);
			}

			prevPixel = pixel;
			prevVille = ville;
		}

		// Fermeture du circuit
        if (firstPixel != null && prevPixel != null && prevPixel != firstPixel) {
            drawSegment(g2d, prevPixel, firstPixel, prevVille, firstVille);
        }

		// MISE EN ÉVIDENCE DU DÉPART
		int r = 8; // rayon
		g2d.setColor(Color.RED);
		g2d.fillOval((int) firstPixel.getX() - r, (int) firstPixel.getY() - r, 2 * r, 2 * r);
		g2d.setColor(Color.BLACK);
		g2d.setStroke(new BasicStroke(1.5f));
		g2d.drawOval((int) firstPixel.getX() - r, (int) firstPixel.getY() - r, 2 * r, 2 * r);

		g2d.dispose();
	}

	/** Trace un segment + le texte “dKm km” au milieu */
	private void drawSegment(Graphics2D g2d, Point2D p1, Point2D p2, Ville3D v1, Ville3D v2) {

		// Ligne principale
		g2d.drawLine((int) p1.getX(), (int) p1.getY(), (int) p2.getX(), (int) p2.getY());

		// Dessine la flèche (tête)
		drawArrowHead(g2d, p1, p2, Color.BLUE);

		// Distance
		double dKm = GeoUtils.distanceEntreVilles(v1, v2);
		String txt = String.format("%.1f km", dKm);

		// Milieu du segment
		int mx = (int) ((p1.getX() + p2.getX()) / 2);
		int my = (int) ((p1.getY() + p2.getY()) / 2);

		// Fond du texte
		g2d.setFont(g2d.getFont().deriveFont(Font.BOLD, 11f));
		FontMetrics fm = g2d.getFontMetrics();
		int tw = fm.stringWidth(txt);
		int th = fm.getAscent();

		g2d.setColor(new Color(255, 255, 255, 200));
		g2d.fillRoundRect(mx - tw / 2 - 3, my - th, tw + 6, th + 4, 6, 6);

		g2d.setColor(Color.BLUE.darker());
		g2d.drawString(txt, mx - tw / 2, my);
	}

	private void drawArrowHead(Graphics2D g2d, Point2D from, Point2D to, Color color) {
		// angle de la flèche
		double phi = Math.toRadians(30);
		// longueur des barbes
		int barb = 10;

		double dy = to.getY() - from.getY();
		double dx = to.getX() - from.getX();
		double theta = Math.atan2(dy, dx);

		double x;
		double y;
		g2d.setPaint(color);

		for (int i = -1; i <= 1; i += 2) {
			double rho = theta + i * phi;
			x = to.getX() - barb * Math.cos(rho);
			y = to.getY() - barb * Math.sin(rho);
			g2d.drawLine((int) to.getX(), (int) to.getY(), (int) x, (int) y);
		}
	}

}
