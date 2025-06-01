package fr.sae.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.io.File;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import fr.sae.app.TableauVilles;


@SuppressWarnings("serial")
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
//		this.setExtendedState(JFrame.MAXIMIZED_BOTH);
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
		//this.graphique = new PlanEuclidien(listeville);
		this.information = new JLabel("Votre fichier a été ouvert avec succès");
		this.ok = new JButton("OK");
		this.ok.addActionListener( e -> this.dispose());
		this.test = new JLabel(this.fichier.getName());
		

		JPanel panneau = new JPanel();
		panneau.setLayout(new BoxLayout(panneau, BoxLayout.Y_AXIS));
		panneau.add(this.graphique);
		panneau.add(information);
		panneau.add(this.ok);

		this.add(panneau);
		this.pack();
		
	}
}
