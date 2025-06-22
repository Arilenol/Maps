package fr.sae.gui.worksPanels;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville;

@SuppressWarnings("serial")
public class VillesPanel extends JPanel {

	private transient TableauVilles tabList;
	private JList<Ville> list;
	private static DefaultListModel<Ville> model = new DefaultListModel<>();

	public VillesPanel(TableauVilles tb) {
		this.tabList = tb;
		this.setVisible(true);
		this.initComposants();
	}

	private void initComposants() {
		JLabel titre;

		// Création des composants
		titre = new JLabel("Ville(s) sélectionnée(s) : ");
		this.list = new JList<>(model);
		this.tabList.getTableauVille().forEach(ville -> model.addElement(ville));
		JScrollPane scrollPane = new JScrollPane(this.list);

		// Modification des composants
		titre.setForeground(Color.white);
		titre.setFont(new Font("SansSerif", Font.BOLD, 17));
		this.list.setBackground(new Color(0xD44239));
		this.list.setForeground(Color.white);
		this.list.setFont(new Font("SansSerif", Font.BOLD, 14));

		// Pour centrer le texte
		DefaultListCellRenderer renderer = new DefaultListCellRenderer() {
			@Override
			public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
					boolean cellHasFocus) {
				JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected,
						cellHasFocus);
				label.setHorizontalAlignment(SwingConstants.CENTER);
				return label;
			}
		};

		this.list.setCellRenderer(renderer);

		// Organisation du panel
		this.setLayout(new BorderLayout());
		this.add(titre, BorderLayout.NORTH);
		this.add(scrollPane, BorderLayout.CENTER);

	}

	/**
	 * Retourne la JList contenant les villes affichées.
	 * 
	 * @return la JList des villes
	 */
	public JList<Ville> getListe() {
		return this.list;
	}

	/**
	 * Supprime un élément du modèle de la liste des villes à partir de son
	 * identifiant.
	 * 
	 * @param id l'identifiant de la ville à supprimer
	 */
	public static void supprElementID(Integer id) {
		for (int i = 0; i < VillesPanel.model.getSize(); i++) {
			if (Objects.equals(VillesPanel.model.get(i).getId(), id)) {
				VillesPanel.model.remove(i);
			}
		}
	}

	/**
	 * Retourne le modèle de la liste des villes.
	 * 
	 * @return le DefaultListModel contenant les villes
	 */
	public static DefaultListModel<Ville> getModel() {
		return model;
	}

	public void updateList(TableauVilles villes) {
		// Récupérer le modèle actuel
		DefaultListModel<Ville> model = (DefaultListModel<Ville>) list.getModel();
		
		// Créer une liste des IDs actuellement présents
		List<Integer> idsActuels = new ArrayList<>();
		for (int i = 0; i < model.getSize(); i++) {
			idsActuels.add(model.get(i).getId());
		}
	
		List<Integer> idsRestants = new ArrayList<>();
		if ("GEO".equals(villes.getTypeCoordonnees())) {
			villes.getTableauVille3D().forEach(v -> idsRestants.add(v.getId()));
		} else {
			villes.getTableauVille2D().forEach(v -> idsRestants.add(v.getId()));
		}
		
		// Trouver les IDs qui ont été supprimés
		idsActuels.removeAll(idsRestants);
		
		// Supprimer chaque élément qui n'est plus présent
		for (Integer id : idsActuels) {
			supprElementID(id);
		}
		
		// Rafraîchir l'affichage
		list.repaint();
	}

	/**
	 * Réinitialise le modèle de la liste des villes, en le vidant.
	 */
	public static void renitialiserModel() {
		VillesPanel.model = new DefaultListModel<>();
	}

}
