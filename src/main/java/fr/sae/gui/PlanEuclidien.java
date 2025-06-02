package fr.sae.gui;

import javax.swing.JFrame;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import fr.sae.app.TableauVilles;

@SuppressWarnings("serial")
public class PlanEuclidien extends JFrame {

    public PlanEuclidien(TableauVilles tabDeVilles) {
    	setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        XYSeries series = new XYSeries("Villes reliés");

        // Faut ajouter les villes ici (x, y)
        // test juste avec des series
        tabDeVilles.getTableauVille2D().forEach(ville -> {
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
        setContentPane(panel);
    }

}
