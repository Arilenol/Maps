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
		if (chemin == null || chemin.getTableauVille().size() < 2)
			return;

		Graphics2D g2d = (Graphics2D) g.create();
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.setColor(Color.BLUE);
		g2d.setStroke(new BasicStroke(2f));

		Rectangle viewport = map.getViewportBounds();
		g2d.translate(-viewport.x, -viewport.y);

		Point2D prevPixel = null;
		Ville3D prevVille = null;

		for (Ville3D ville : this.chemin.getTableauVille3D()) {
			GeoPosition gp = new GeoPosition(ville.getLatitude(), ville.getLongitude());
			Point2D pixel = map.getTileFactory().geoToPixel(gp, map.getZoom());

			if (prevPixel != null) {

				/* 1. Segment */
				g2d.drawLine((int) prevPixel.getX(), (int) prevPixel.getY(), (int) pixel.getX(), (int) pixel.getY());

				/* 2. Distance pour ce segment */
				double dKm = GeoUtils.distanceEntreVilles(prevVille, ville);
				String txt = String.format("%.1f km", dKm);

				/* 3. Milieu du segment */
				int mx = (int) ((prevPixel.getX() + pixel.getX()) / 2);
				int my = (int) ((prevPixel.getY() + pixel.getY()) / 2);

				/* 4. Petit fond + texte */
				g2d.setFont(g2d.getFont().deriveFont(Font.BOLD, 11f));
				FontMetrics fm = g2d.getFontMetrics();
				int tw = fm.stringWidth(txt), th = fm.getAscent();

				g2d.setColor(new Color(255, 255, 255, 200));
				g2d.fillRoundRect(mx - tw / 2 - 3, my - th, tw + 6, th + 4, 6, 6);

				g2d.setColor(Color.BLUE.darker());
				g2d.drawString(txt, mx - tw / 2, my);
			}

			prevPixel = pixel;
			prevVille = ville;
		}
		g2d.dispose();
	}
}