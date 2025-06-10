package fr.sae.gui;

import java.awt.Dimension;
import java.awt.event.MouseEvent;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

import javax.swing.JPanel;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartMouseEvent;
import org.jfree.chart.ChartMouseListener;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.entity.ChartEntity;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import fr.sae.app.TableauVilles;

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
        this.series = new XYSeries("Villes reliés");

        // Faut ajouter les villes ici (x, y)
        // test juste avec des series
        tab.getTableauVille2D().forEach(ville -> {
        	series.add(ville.getX(),ville.getY());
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

        // Permet d'afficher à la fois les points ET les lignes qui les relient
        XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();
        renderer.setSeriesLinesVisible(0, true);
        renderer.setSeriesShapesVisible(0, true);

        plot.setRenderer(renderer);
        

        ChartPanel panel = new ChartPanel(chart);
        panel.setPreferredSize(new Dimension(900, 500)); 
        
        panel.addChartMouseListener(new ChartMouseListener() {
            @Override
            public void chartMouseClicked(ChartMouseEvent event) {
                ChartEntity entity = event.getEntity();

                // Récupère les coordonnées du clic en pixels
                MouseEvent mouse = event.getTrigger();
                Point2D p = panel.translateScreenToJava2D(mouse.getPoint());

                XYPlot plot = (XYPlot) chart.getPlot();
                Rectangle2D dataArea = panel.getScreenDataArea();
                double chartX = plot.getDomainAxis().java2DToValue(p.getX(), dataArea, plot.getDomainAxisEdge());
                double chartY = plot.getRangeAxis().java2DToValue(p.getY(), dataArea, plot.getRangeAxisEdge());

                // Ajoute le point aux données
                series.add(chartX, chartY);
            }

            @Override
            public void chartMouseMoved(ChartMouseEvent event) {
                // Rien ici
            }
        });
        this.add(panel);
	}
    
}
