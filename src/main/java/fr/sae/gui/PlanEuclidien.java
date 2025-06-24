package fr.sae.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Shape;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.Optional;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartMouseEvent;
import org.jfree.chart.ChartMouseListener;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.annotations.XYTextAnnotation;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.chart.ui.TextAnchor;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville2D;
import fr.sae.gui.worksPanels.VillesPanel;

@SuppressWarnings("serial")
public class PlanEuclidien extends JPanel implements PlanItineraire {

	private transient TableauVilles tab;
	private XYSeries series;
	private static final String ROUTE = "Route";
	private static final String TITRE = "Villes reliées";
	private static final String NOMDATA = "Sélection";

	public PlanEuclidien(TableauVilles tabDeVilles) {
		this.tab = tabDeVilles;
		setVisible(true);

		this.initComposants();
	}

	private void initComposants() {
		XYSeriesCollection dataset;
		this.setLayout(new BorderLayout());

		this.series = new XYSeries(TITRE);

		// Ajout des points
		tab.getTableauVille2D().forEach(ville -> series.add(ville.getX(), ville.getY()));

		dataset = new XYSeriesCollection(); // Initialisation de l'attribut dataset
		dataset.addSeries(series);

		JFreeChart chart = ChartFactory.createXYLineChart("Vos évènements", // titre
				"X", // label axe X
				"Y", // label axe Y
				dataset, // données
				PlotOrientation.VERTICAL, // orientation
				true, // afficher la légende
				true, // tooltips
				false // URLs
		);

		XYPlot plot = chart.getXYPlot();
		XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();
		renderer.setSeriesLinesVisible(0, false);
		renderer.setSeriesShapesVisible(0, true);

		// Forme plus grosse
		Shape shape = new Ellipse2D.Double(-6, -6, 12, 12); // rayon plus large
		renderer.setSeriesShape(0, shape);

		// Tooltip
		renderer.setSeriesToolTipGenerator(0, (dataset1, seriesIndex, item) -> {
			double x = dataset1.getXValue(seriesIndex, item);
			double y = dataset1.getYValue(seriesIndex, item);

			return tab.getTableauVille2D().stream()
					.filter(v -> Math.abs(v.getX() - x) < 0.001 && Math.abs(v.getY() - y) < 0.001).findFirst()
					.map(v -> String.format("Ville %d : (x = %.2f, y = %.2f)", v.getId(), v.getX(), v.getY()))
					.orElse(String.format("(x = %.2f, y = %.2f)", x, y));
		});

		plot.setRenderer(renderer);

		ChartPanel panel = new ChartPanel(chart);
		panel.setPreferredSize(new Dimension(900, 500));
		panel.addChartMouseListener(new ChartMouseListener() {
			@Override
			public void chartMouseClicked(ChartMouseEvent event) {

				// Récupère les coordonnées du clic en pixels
				MouseEvent mouse = event.getTrigger();
				Point2D p = panel.translateScreenToJava2D(mouse.getPoint());

				XYPlot plot = (XYPlot) chart.getPlot();
				Rectangle2D dataArea = panel.getScreenDataArea();
				double chartX = plot.getDomainAxis().java2DToValue(p.getX(), dataArea, plot.getDomainAxisEdge());
				double chartY = plot.getRangeAxis().java2DToValue(p.getY(), dataArea, plot.getRangeAxisEdge());

				
				Integer id = null;

				if (tab.getTableauVille2D().isEmpty()) {
					id = 1;
				} else {
					id = tab.getTableauVille2D().getLast().getId() + 1;
				}
				Ville2D nouv = new Ville2D(id, (Math.round(chartX*100.0))/100.0, (Math.round(chartY*100.0))/100.0);
				try {
					tab.ajouterVille(nouv);
					VillesPanel.getModel().addElement(nouv);

					// Ajoute le point aux données
					series.add(chartX, chartY);
				} catch (Exception e) {
					JOptionPane.showMessageDialog(PlanEuclidien.this, "Erreur", "Erreur", JOptionPane.ERROR_MESSAGE);
				}

			}

			@Override
			public void chartMouseMoved(ChartMouseEvent event) {
				// Rien ici
			}
		});
		// Pour avoir les informations à la volée
		this.add(panel, BorderLayout.CENTER);
	}

	public void pointSelectionnee(Integer id) {
		// Trouver la ville correspondante dans la liste
		Optional<Ville2D> optVille = tab.getTableauVille2D().stream().filter(v -> v.getId().equals(id)).findFirst();

		if (optVille.isEmpty()) {
			// Silencieusement ignorer si la ville n'existe pas
			return;
		}

		Ville2D ville = optVille.get();

		// Récupérer le ChartPanel et le XYPlot
		ChartPanel chartPanel = (ChartPanel) getComponent(0);
		XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();
		XYSeriesCollection datasetActuel = (XYSeriesCollection) plot.getDataset();

		// Supprimer l'ancienne série "Sélection" si elle existe
		int indexSerieSelection = datasetActuel.getSeriesIndex(NOMDATA);
		if (indexSerieSelection >= 0) {
			datasetActuel.removeSeries(indexSerieSelection);
		}

		// Créer une forme personnalisée (un carré)
		Shape formeSpeciale = new Rectangle2D.Double(-8, -8, 16, 16);

		// Récupère le renderer du graphique
		XYLineAndShapeRenderer renderer = (XYLineAndShapeRenderer) plot.getRenderer();

		// Créer une nouvelle série pour le point sélectionné
		XYSeries highlighted = new XYSeries(NOMDATA);
		highlighted.add(ville.getX(), ville.getY());
		datasetActuel.addSeries(highlighted);

		// Activer la série avec une forme différente et une couleur visible
		int nouvelIndexSelection = datasetActuel.getSeriesIndex(NOMDATA);
		renderer.setSeriesShape(nouvelIndexSelection, formeSpeciale);
		renderer.setSeriesPaint(nouvelIndexSelection, Color.RED);
		renderer.setSeriesShapesVisible(nouvelIndexSelection, true);
		renderer.setSeriesLinesVisible(nouvelIndexSelection, false); // juste le point

		chartPanel.repaint();
	}

	@Override
	public void tracerItineraire(TableauVilles chemin) {

		// Récupérer plot, dataset et renderer
		ChartPanel chartPanel = (ChartPanel) getComponent(0);
		XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();
		XYSeriesCollection dataset = (XYSeriesCollection) plot.getDataset();
		XYLineAndShapeRenderer renderer = (XYLineAndShapeRenderer) plot.getRenderer();

		// Nettoyer l’ancien itinéraire s’il existe (nom de série = "Route")
		int idxAncienne = dataset.getSeriesIndex(ROUTE);
		if (idxAncienne >= 0) {
			dataset.removeSeries(idxAncienne);
		}

		// Supprimer les annotations distance précédentes
		plot.clearAnnotations();

		// Construire la nouvelle série "Route"
		XYSeries route = new XYSeries(ROUTE, false, true);
		chemin.getTableauVille2D().forEach(v -> route.add(v.getX(), v.getY()));

		// Petite sécurité : au moins deux points pour tracer une ligne
		if (route.getItemCount() < 2) {
			repaint();
			return;
		}

		dataset.addSeries(route);
		int newIndex = dataset.getSeriesIndex(ROUTE);

		// Personnaliser l’apparence de cette série
		renderer.setSeriesLinesVisible(newIndex, true);
		renderer.setSeriesShapesVisible(newIndex, true); // petits marqueurs
		renderer.setSeriesShape(newIndex, new Ellipse2D.Double(-3, -3, 6, 6));
		renderer.setSeriesPaint(newIndex, Color.BLUE); // ligne + points bleus

		// --- AJOUTER LES DISTANCES ENTRE LES POINTS ---
		for (int i = 1; i < chemin.getTableauVille2D().size(); i++) {
			Ville2D v1 = chemin.getTableauVille2D().get(i - 1);
			Ville2D v2 = chemin.getTableauVille2D().get(i);

			// Calculer distance euclidienne simple
			double dx = v2.getX() - v1.getX();
			double dy = v2.getY() - v1.getY();
			double dist = Math.sqrt(dx * dx + dy * dy);

			// Position moyenne entre les deux points
			double xm = (v1.getX() + v2.getX()) / 2;
			double ym = (v1.getY() + v2.getY()) / 2;

			// Formater la distance (2 décimales)
			String distStr = String.format("%.2f", dist);

			// Créer une annotation texte
			XYTextAnnotation annotation = new XYTextAnnotation(distStr, xm, ym);
			annotation.setFont(new Font("SansSerif", Font.PLAIN, 12));
			annotation.setPaint(Color.RED);

			// Décalage vertical pour ne pas chevaucher la ligne
			annotation.setTextAnchor(TextAnchor.BOTTOM_CENTER);

			plot.addAnnotation(annotation);
		}
	}

	public void enleverPointEuc(int id) {
		ChartPanel chartPanel = (ChartPanel) getComponent(0);
		XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();

		XYSeriesCollection datasetActuel = (XYSeriesCollection) plot.getDataset();

		Optional<Ville2D> optVille = tab.getTableauVille2D().stream().filter(v -> v.getId() == id).findFirst();

		if (!optVille.isPresent()) {
			XYSeries nouvelleSerieVilles = new XYSeries(TITRE);

			for (Ville2D ville : tab.getTableauVille2D()) {
				nouvelleSerieVilles.add(ville.getX(), ville.getY());
			}
			int indexVillesReliees = datasetActuel.getSeriesIndex(TITRE);
			if (indexVillesReliees >= 0) {
				datasetActuel.removeSeries(indexVillesReliees);
				datasetActuel.addSeries(nouvelleSerieVilles);
			}
			this.series = nouvelleSerieVilles;
		} else {
			cherchePointASuppr(datasetActuel, optVille);
		}
		int indexSerieSelection = datasetActuel.getSeriesIndex(NOMDATA);
		if (indexSerieSelection >= 0) {
			datasetActuel.removeSeries(indexSerieSelection);
		}

		chartPanel.repaint();
	}

	/**
	 * @param datasetActuel
	 * @param optVille
	 */
	private void cherchePointASuppr(XYSeriesCollection datasetActuel, Optional<Ville2D> optVille) {
		Ville2D ville = optVille.get();
		XYSeries serieVillesReliees = null;
		int indexSerieVillesReliees = datasetActuel.getSeriesIndex(TITRE);
		if (indexSerieVillesReliees >= 0) {
			serieVillesReliees = datasetActuel.getSeries(indexSerieVillesReliees);

			// Chercher et supprimer le point correspondant
			for (int i = 0; i < serieVillesReliees.getItemCount(); i++) {
				double x = serieVillesReliees.getX(i).doubleValue();
				double y = serieVillesReliees.getY(i).doubleValue();

				if (Math.abs(x - ville.getX()) < 0.001 && Math.abs(y - ville.getY()) < 0.001) {
					serieVillesReliees.remove(i);
					break;
				}
			}
		}
	}

	/**
	 * Ajoute un point au plan euclidien
	 * 
	 * @param ville La ville à ajouter
	 */
	public void ajouterPoint(Ville2D ville) {
		// Ajouter le point à la série principale
		series.add(ville.getX(), ville.getY());

		// Rafraîchir l'affichage
		ChartPanel chartPanel = (ChartPanel) getComponent(0);
		chartPanel.repaint();
	}
}