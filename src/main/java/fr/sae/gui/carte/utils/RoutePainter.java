package fr.sae.gui.carte.utils;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.Point2D;
import java.util.List;

import org.jxmapviewer.JXMapViewer;
import org.jxmapviewer.painter.Painter;
import org.jxmapviewer.viewer.GeoPosition;

public class RoutePainter implements Painter<JXMapViewer> {

	private final List<GeoPosition> chemin;

	public RoutePainter(List<GeoPosition> track) {
		this.chemin = track;
	}

	@Override
	public void paint(Graphics2D g, JXMapViewer map, int w, int h) {
		if (chemin == null || chemin.size() < 2)
			return;

		// Copie pour ne pas modifier le Graphics d’origine
		Graphics2D g2d = (Graphics2D) g.create();
		g2d.setColor(Color.BLUE);
		g2d.setStroke(new BasicStroke(2f));

		// Permet de travailler en coordonnées écran
		Rectangle viewport = map.getViewportBounds();
		g2d.translate(-viewport.x, -viewport.y);

		Point2D prevPt = null;
		for (GeoPosition gp : chemin) {
			Point2D pt = map.getTileFactory().geoToPixel(gp, map.getZoom());
			if (prevPt != null) {
				g2d.drawLine((int) prevPt.getX(), (int) prevPt.getY(), (int) pt.getX(), (int) pt.getY());
			}
			prevPt = pt;
		}
		g2d.dispose();
	}
}
