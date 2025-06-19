package fr.sae.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Shape;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartMouseEvent;
import org.jfree.chart.ChartMouseListener;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville2D;
import fr.sae.gui.worksPanels.VillesPanel;

@SuppressWarnings("serial")
public class PlanEuclidien extends JPanel {

	private TableauVilles tab;
	private XYSeries series;

	public PlanEuclidien(TableauVilles tabDeVilles) {
		this.tab = tabDeVilles;
		setVisible(true);

		this.initComposants();
	}

	private void initComposants() {
		this.setLayout(new BorderLayout());

		this.series = new XYSeries("Villes reliées");

		// Ajout des points
		tab.getTableauVille2D().forEach(ville -> {
			series.add(ville.getX(), ville.getY());
		});

		XYSeriesCollection dataset = new XYSeriesCollection();
		dataset.addSeries(series);

        JFreeChart chart = ChartFactory.createXYLineChart(
                "Vos évènements",          // titre
                "X",                       // label axe X
                "Y",                       // label axe Y
                dataset,                   // données
                PlotOrientation.VERTICAL,  // orientation
                true,                      // afficher la légende
                true,                      // tooltips
                false                      // URLs
        );

		XYPlot plot = chart.getXYPlot();
		XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();
		renderer.setSeriesLinesVisible(0, true);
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
                Ville2D nouv = new Ville2D(id, chartX, chartY);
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

		panel.setDisplayToolTips(true); // <- Crucial

		this.add(panel, BorderLayout.CENTER);
	}
}