package vue;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.io.File;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;

import app.TableauVilles;

public class PageTravail extends JFrame {

	private JLabel information;
	private JLabel test;
	private JButton ok;
	private File fichier;
	private JComponent graphique;
	
	public PageTravail(File fichier) {
		this.fichier = fichier;
		this.setTitle("Page de Travail");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLayout(new BorderLayout());
		
		


		
		this.initComposant();
		this.setMinimumSize(new Dimension(700, 550));
		this.setSize(400, 200);
		this.setLocationRelativeTo(null);
		this.setVisible(true);
	}

	private void initComposant() {
		TableauVilles listeville = new TableauVilles();
		try {
			listeville.setTableauvilledepFichier(fichier.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		this.graphique = new PlanEuclidien(listeville);
		this.information = new JLabel("Votre fichier a été ouvert avec succès");
		this.ok = new JButton("OK");
		this.ok.addActionListener( e -> this.dispose());
		this.test = new JLabel(this.fichier.getName());
		

		
		this.setLayout(new BorderLayout());
		this.add(this.graphique, BorderLayout.CENTER);
		this.add(this.information, BorderLayout.NORTH);
		this.add(this.ok, BorderLayout.SOUTH);
		
	}
}
