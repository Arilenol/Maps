package fr.sae.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Shape;
import java.awt.geom.Ellipse2D;

import javax.swing.JPanel;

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
            "Parcours des villes",
            "X", "Y",
            dataset,
            PlotOrientation.VERTICAL,
            true,
            true,
            false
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
            .filter(v -> Math.abs(v.getX() - x) < 0.001 && Math.abs(v.getY() - y) < 0.001)
            .findFirst()
            .map(v -> String.format("Ville %d : (x = %.2f, y = %.2f)", v.getId(), v.getX(), v.getY()))
            .orElse(String.format("(x = %.2f, y = %.2f)", x, y));
});


    plot.setRenderer(renderer);

    ChartPanel panel = new ChartPanel(chart);
    panel.setPreferredSize(new Dimension(900, 500));
    panel.setDisplayToolTips(true); // <- Crucial

    this.add(panel, BorderLayout.CENTER);
}
}