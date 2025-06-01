package fr.sae.gui;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

public class PlanEuclidien extends JFrame {

    public PlanEuclidien() {
        XYSeries series = new XYSeries("Points reliés");

        // Faut ajouter les villes ici (x, y)
        // test juste avec des series
        series.add(1, 5);
        series.add(2, 7);
        series.add(3, 6);
        series.add(4, 8);
        series.add(5, 4);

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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PlanEuclidien example = new PlanEuclidien();
            example.setSize(800, 400);
            example.setLocationRelativeTo(null);
            example.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            example.setVisible(true);
        });
    }
}
