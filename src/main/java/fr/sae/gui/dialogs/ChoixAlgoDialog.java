package fr.sae.gui.dialogs;

import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

@SuppressWarnings("serial")
public class ChoixAlgoDialog extends JDialog {

	public enum Algo {
		INSERTION, GLOUTON, RANDOM, PCCVR
	}

	private Algo choix = null; // valeur retournée si OK

	public ChoixAlgoDialog(JFrame owner) {
		super(owner, "Choix de l'algorithme", true);
		this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		this.initComposants();
		this.pack();
		this.setResizable(false);
		this.setLocationRelativeTo(owner);
	}

	/** Renvoie le choix ou null si Annuler/fermeture. */
	public Algo getChoix() {
		return choix;
	}

	private void initComposants() {
		/* Titre */
		JLabel titre = new JLabel("Quel algorithme utiliser ?");
		titre.setFont(titre.getFont().deriveFont(Font.BOLD, 16f));
		titre.setAlignmentX(Component.CENTER_ALIGNMENT);

		/* Radio boutons */
		JRadioButton rbInsertion = createRadio("Algo Insertion");
		JRadioButton rbGlouton = createRadio("Algo Glouton");
		JRadioButton rbRandom = createRadio("Algo Random");
		JRadioButton rbPCCVR = createRadio("Algo PCCVR");

		ButtonGroup group = new ButtonGroup();
		group.add(rbInsertion);
		group.add(rbGlouton);
		group.add(rbRandom);
		group.add(rbPCCVR);

		rbInsertion.setSelected(true); // valeur par défaut

		/* Boutons OK/Annuler */
		JButton ok = new JButton("OK");
		JButton cancel = new JButton("Annuler");

		ok.addActionListener(e -> {
			if (rbInsertion.isSelected())
				choix = Algo.INSERTION;
			else if (rbGlouton.isSelected())
				choix = Algo.GLOUTON;
			else if (rbRandom.isSelected())
				choix = Algo.RANDOM;
				else
				choix =Algo.PCCVR;
			dispose();
		});

		cancel.addActionListener(e -> {
			choix = null;
			dispose();
		});

		   JPanel content = new JPanel(new GridBagLayout());
		    content.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		    GridBagConstraints gbc = new GridBagConstraints();
		    gbc.insets  = new Insets(5, 0, 5, 0);   // espace vertical
		    gbc.anchor  = GridBagConstraints.WEST;  // tout collé à gauche
		    gbc.fill    = GridBagConstraints.NONE;
		    gbc.weightx = 1;                        // laisse de la place au texte

		    int y = 0;

		    // Titre (sur toute la ligne)
		    gbc.gridx = 0; gbc.gridy = y++;
		    gbc.gridwidth = 2;
		    content.add(titre, gbc);

		    // Espacement
		    gbc.gridy = y++; gbc.gridwidth = 2; gbc.insets = new Insets(10, 0, 5, 0);
		    content.add(Box.createVerticalStrut(1), gbc);
		    gbc.insets = new Insets(5, 0, 5, 0);

		    // Radio boutons (une colonne, alignés à gauche)
		    gbc.gridwidth = 1;
		    gbc.gridx = 0; gbc.gridy = y++;
		    content.add(rbInsertion, gbc);

		    gbc.gridy = y++;
		    content.add(rbGlouton, gbc);

		    gbc.gridy = y++;
		    content.add(rbRandom, gbc);

			gbc.gridy = y++;
		    content.add(rbPCCVR, gbc);

		    // “colle” le panneau de boutons en bas à droite
		    gbc.weighty = 1;                        
		    gbc.gridy = y++;                         
		    content.add(Box.createVerticalGlue(), gbc);

		    JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
		    btnPanel.add(cancel);
		    btnPanel.add(ok);

		    gbc.gridx = 0; gbc.gridy = y;
		    gbc.gridwidth = 2;
		    gbc.anchor = GridBagConstraints.EAST;
		    gbc.weighty = 0;
		    content.add(btnPanel, gbc);

		    setContentPane(content);
		    getRootPane().setDefaultButton(ok);
	}

	private JRadioButton createRadio(String text) {
		JRadioButton rb = new JRadioButton(text);
		rb.setFocusable(false);
		rb.setFont(rb.getFont().deriveFont(Font.PLAIN, 14f));
		return rb;
	}
}