package fr.sae.gui.dialogs;

import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.WindowConstants;

@SuppressWarnings("serial")
public class ChoixFichierDialog extends JDialog {

	private JButton ok;
	private JRadioButton choixEuc;
	private JRadioButton choixGeo;

	public ChoixFichierDialog(JFrame parent) {
		super(parent, "Mon choix de fichier", true);
		this.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
		this.initComposants();
		this.setResizable(false);
		this.setLocationRelativeTo(null);
	}

	private void initComposants() {
		JLabel txt;
		JPanel panneau = new JPanel(new GridBagLayout());
		GridBagConstraints gc = new GridBagConstraints();

		this.ok = new JButton("OK");
		this.ok.addActionListener(event -> this.dispose());

		txt = new JLabel("Veuillez choisir un format de plan : ");
		txt.setFont(new Font("Sans Serif", Font.PLAIN, 15));

		this.choixEuc = new JRadioButton("Plan Euclidien");
		this.choixGeo = new JRadioButton("Plan Géographique");
		// Pour que 1 seul soit cliquable
		ButtonGroup boutons = new ButtonGroup();
		boutons.add(choixEuc);
		boutons.add(choixGeo);

		gc.gridy = 0;
		gc.gridx = 0;
		gc.weightx = 1;
		gc.weighty = 1;
		gc.insets = new Insets(5, 5, 5, 5);
		panneau.add(txt, gc);

		gc.gridy = 1;
		panneau.add(this.choixEuc, gc);
		gc.gridx = 1;
		panneau.add(this.choixGeo, gc);

		gc.gridy = 2;
		gc.gridx = 0;
		gc.gridwidth = 2;
		gc.anchor = GridBagConstraints.CENTER;
		panneau.add(this.ok, gc);

		this.add(panneau);
		this.pack();
	}

	public JButton getOk() {
		return ok;
	}

	public JRadioButton getChoixEuc() {
		return choixEuc;
	}

	public JRadioButton getChoixGeo() {
		return choixGeo;
	}
}
