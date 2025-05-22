package vue;

import javax.swing.*;

import app.TableauVilles;
import app.Ville2D;

import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class PlanEuclidien extends JComponent {

	private TableauVilles listeville;
	
	public PlanEuclidien(TableauVilles arrayofcity) {
		this.listeville = arrayofcity;	
		this.setPreferredSize(new Dimension(500,500));
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g;
		g2.setColor(Color.RED);
		g2.setStroke(new BasicStroke(12.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		Ville2D miniX = this.listeville.getTableauville().get(0);
		Ville2D miniY = this.listeville.getTableauville().get(0);
		Ville2D maxX = this.listeville.getTableauville().get(0);
		Ville2D maxY = this.listeville.getTableauville().get(0);
		for (Ville2D ville : this.listeville.getTableauville()) {
			if (miniX.getX()>ville.getX()) {
				miniX = ville;
			}
			if (miniY.getY()>ville.getY()) {
				miniY = ville;
			}
			if (maxX.getX()<ville.getX()) {
				maxX = ville;
			}
			if (maxY.getY()<ville.getY()) {
				maxY = ville;
			}
			
			g2.drawLine((int) miniX.getX(), (int) miniX.getX(), (int) maxX.getX(), (int) maxX.getX());
			g2.drawLine((int) miniY.getY(), (int) miniY.getY(), (int) maxY.getY(), (int) maxY.getY());
			
			
//			g2.fillOval((int) ville.getX(), (int)ville.getY(), 5, 5);
		}
		
		
		
	}

	


}
