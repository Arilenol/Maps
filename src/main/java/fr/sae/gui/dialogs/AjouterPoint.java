package fr.sae.gui.dialogs;

import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

@SuppressWarnings("serial")
public class AjouterPoint extends JDialog {

	private JFrame fenetreParent;
	private JLabel txt;
	private JLabel longitude;
	private JLabel latitude;
	private double longSaisi = Double.NaN;
	private double latSaisi = Double.NaN;
	private JTextField tflong;
	private JTextField tflat;
	private JButton annuler;
	private JButton ok;
	private boolean confirmed = false;

	public AjouterPoint(JFrame parent) {
		super(parent, "Mon choix de fichier", true);
		this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

		this.initComposants();
		this.initEcouteurs();
		this.setResizable(false);
		this.setLocationRelativeTo(null);
	}

	private void initComposants() {
		// Création des composants
		this.txt = new JLabel("Remplissez les champs ci-dessous pour obtenir votre nouveau lieu");

		this.longitude = new JLabel("Longitude : ");
		this.latitude = new JLabel("Latitude : ");
		this.tflat = new JTextField(5);
		this.tflong = new JTextField(5);
		this.ok = new JButton("OK");
		this.annuler = new JButton("Annuler");

		// Organisation sur la fenetre de dialogue
		JPanel panneau = new JPanel(new GridBagLayout());
		panneau.setLayout(new GridBagLayout());
		GridBagConstraints gc = new GridBagConstraints();
		gc.insets = new Insets(5, 5, 5, 5);
		gc.gridy = 0;
		gc.gridx = 0;
		gc.gridwidth = 2;
		panneau.add(this.txt, gc);

		gc.gridwidth = 1;
		gc.gridy = 1;
		panneau.add(this.latitude, gc);

		gc.gridx = 1;
		gc.fill = GridBagConstraints.HORIZONTAL;
		panneau.add(this.tflat, gc);

		gc.fill = GridBagConstraints.NONE;
		gc.gridy = 2;
		gc.gridx = 0;
		panneau.add(this.longitude, gc);

		gc.fill = GridBagConstraints.HORIZONTAL;
		gc.gridx = 1;
		panneau.add(this.tflong, gc);
		gc.fill = GridBagConstraints.NONE;

		JPanel tmp = new JPanel();
		tmp.setLayout(new FlowLayout(FlowLayout.CENTER));
		tmp.add(this.annuler);
		tmp.add(this.ok);

		gc.gridy = 3;
		gc.gridx = 0;
		gc.gridwidth = 2;
		panneau.add(tmp, gc);
		this.add(panneau);
		this.pack();
	}

	private void initEcouteurs() {
		this.annuler.addActionListener(event -> {
			this.confirmed = true;
			this.dispose();
		});
		this.ok.addActionListener(event -> {

			try {
				this.latSaisi = this.getLatText();
				this.longSaisi = this.getLongText();
				this.dispose();
			} catch (NumberFormatException ex) {
				int retry = JOptionPane.showConfirmDialog(this,
						"Latitude ou longitude invalide.\nVoulez-vous réessayer ?", "Erreur de saisie",
						JOptionPane.YES_NO_OPTION, JOptionPane.ERROR_MESSAGE);

				if (retry == JOptionPane.YES_OPTION) {
					new AjouterPoint(this.fenetreParent);
				} else if (retry == JOptionPane.NO_OPTION) {
					this.dispose();
				}
			}
		});
	}

	private double getLatText() throws NumberFormatException {
		return Double.parseDouble(tflat.getText().trim());
	}

	private double getLongText() throws NumberFormatException {
		return Double.parseDouble(tflong.getText().trim());
	}

	public double getLongSaisi() {
		return longSaisi;
	}

	public double getLatSaisi() {
		return latSaisi;
	}

	public boolean isConfirmed() {
		return confirmed;
	}

}
