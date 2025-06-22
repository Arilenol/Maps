package fr.sae.gui.worksPanels.utils;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.WindowConstants;

import fr.sae.app.EucUtils;
import fr.sae.app.GeoUtils;
import fr.sae.app.TableauVilles;
import fr.sae.app.Ville2D;
import fr.sae.app.Ville3D;
import fr.sae.gui.utils.AbstractActionArrierePlan;
import fr.sae.gui.utils.ActionArrierePlan;
import fr.sae.gui.utils.ExecutionActionArrierePlan;

@SuppressWarnings("serial")
public class TableauDesDistances extends JFrame {

	private transient ExecutionActionArrierePlan execDistanceVilles3D = new ExecutionActionArrierePlan();
	private transient ExecutionActionArrierePlan execDistanceVilles2D = new ExecutionActionArrierePlan();
	private JFrame fenetre = this;
	private transient TableauVilles listeVilles;

	public TableauDesDistances(TableauVilles tab) {
		this.setTitle("Distance entre les villes");
		this.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
		this.listeVilles = tab;
		this.initComposants();
		this.pack();
		this.setMinimumSize(new Dimension(600, 500));
		this.setLocationRelativeTo(null);
		this.setVisible(true);
	}

	private void initComposants() {
		System.out.println(this.listeVilles.getTypeCoordonnees());
		switch (this.listeVilles.getTypeCoordonnees()) {
		case "GEO" -> this.execDistanceVilles3D.execution(actionDistanceVilles3D);
		case "EUC_2D" -> this.execDistanceVilles2D.execution(actionDistanceVilles2D);
		default -> throw new IllegalArgumentException("Unexpected value: " + this.listeVilles.getTypeCoordonnees());
		}

	}

	private transient ActionArrierePlan<Object[][]> actionDistanceVilles3D = new AbstractActionArrierePlan<>() {
		@Override
		public Object[][] actionEnArrierePlan() {
			List<Ville3D> villes = listeVilles.getTableauVille3D();
			int n = villes.size();
			// Données : n x (n+1) avec la 1ère colonne = ID de la ligne
			Object[][] donnees = new Object[n][n + 1];
			for (int i = 0; i < n; i++) {
				// entête de ligne
				donnees[i][0] = villes.get(i).getId();
				for (int j = 0; j < n; j++) {
					if (i == j) {
						donnees[i][j + 1] = "0";
					} else {
						donnees[i][j + 1] = GeoUtils.distanceEntreVilles(villes.get(i), villes.get(j));
					}
				}
			}

			return donnees;
		}

		/**
		 * Retour sur l’EDT
		 */
		@Override
		public void retourAction(Object[][] donnees) {
			String[] colonnes = genererColonnes();
			JScrollPane scrollPane = new JScrollPane(createDistanceTable(donnees, colonnes));
			// On veut remplacer l’ancien contenu
			fenetre.getContentPane().removeAll();
			fenetre.add(scrollPane, BorderLayout.CENTER);
		}

		private String[] genererColonnes() {
			List<Ville3D> villes = listeVilles.getTableauVille3D(); // ou Ville2D selon le type
			int n = villes.size();
			String[] colonnes = new String[n + 1];
			colonnes[0] = "Ville";

			for (int i = 0; i < n; i++) {
				colonnes[i + 1] = String.valueOf(villes.get(i).getId());
			}

			return colonnes;
		}
	};

	private transient ActionArrierePlan<Object[][]> actionDistanceVilles2D = new AbstractActionArrierePlan<>() {
		@Override
		public Object[][] actionEnArrierePlan() {
			List<Ville2D> villes = listeVilles.getTableauVille2D();
			int n = villes.size();
			// Données : n x (n+1) avec la 1ère colonne = ID de la ligne
			Object[][] donnees = new Object[n][n + 1];
			for (int i = 0; i < n; i++) {
				// entête de ligne
				donnees[i][0] = villes.get(i).getId();
				for (int j = 0; j < n; j++) {
					if (i == j) {
						donnees[i][j + 1] = "0";
					} else {
						donnees[i][j + 1] = EucUtils.distanceEntreDeuxPoints(villes.get(i), villes.get(j));
					}
				}
			}

			return donnees;
		}

		/**
		 * Retour sur l’EDT
		 */
		@Override
		public void retourAction(Object[][] donnees) {
			String[] colonnes = genererColonnes();
			JScrollPane scrollPane = new JScrollPane(createDistanceTable(donnees, colonnes));
			// On veut remplacer l’ancien contenu
			fenetre.getContentPane().removeAll();
			fenetre.add(scrollPane, BorderLayout.CENTER);
		}

		private String[] genererColonnes() {
			List<Ville2D> villes = listeVilles.getTableauVille2D();
			int n = villes.size();
			String[] colonnes = new String[n + 1];
			colonnes[0] = "Ville";

			for (int i = 0; i < n; i++) {
				colonnes[i + 1] = String.valueOf(villes.get(i).getId());
			}

			return colonnes;
		}
	};

	private JTable createDistanceTable(Object[][] donnees, String[] colonnes) {
		JTable table = new JTable(donnees, colonnes) {
			@Override
			public boolean isCellEditable(int r, int c) {
				return false;
			}

			@Override
			public String getToolTipText(MouseEvent e) {
				int r = rowAtPoint(e.getPoint());
				int c = columnAtPoint(e.getPoint());

				// entête ou hors table
				if (r < 0 || c < 1)
					return null;

				Object v = getValueAt(r, c);
				if (v == null || "0".equals(v))
					return "Même ville : distance nulle";

				double d = Double.parseDouble(v.toString());
				return String.format("%.2f km", d);
			}
		};

		table.setRowHeight(20);
		table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		for (int c = 0; c < table.getColumnCount(); c++) {
			table.getColumnModel().getColumn(c).setPreferredWidth(60);
		}
		return table;
	}

}
