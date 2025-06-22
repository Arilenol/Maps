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
import javax.swing.WindowConstants;

@SuppressWarnings("serial")
public class AjouterPoint extends JDialog {

	private JFrame fenetreParent;

	private double coordX = Double.NaN;
	private double coordY = Double.NaN;
	private JTextField tfCoordX;
	private JTextField tfCoordY;
	private JButton annuler;
	private JButton ok;
	private boolean confirmed = false;
	private boolean isGeo; // True pour coordonnées géographiques, false pour coordonnées euclidiennes

	/**
	 * Constructeur avec paramètre indiquant le type de coordonnées
	 * @param parent La fenêtre parente
	 * @param isGeo True pour des coordonnées géographiques (latitude/longitude), 
	 *              False pour coordonnées euclidiennes (x/y)
	 */
	public AjouterPoint(JFrame parent, boolean isGeo) {
		super(parent, "Ajouter un point", true);
		this.fenetreParent = parent;
		this.isGeo = isGeo;
		this.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

		this.initComposants();
		this.initEcouteurs();
		this.setResizable(false);
		this.setLocationRelativeTo(null);
	}
	
	/**
	 * Constructeur par défaut - assume des coordonnées géographiques
	 * @param parent La fenêtre parente
	 */
	public AjouterPoint(JFrame parent) {
		this(parent, true);
	}

	private void initComposants() {
		JLabel txt;
		JLabel labelX;
		JLabel labelY;
		
		// Adapter les libellés selon le type de coordonnées
		if (isGeo) {
			txt = new JLabel("Remplissez les champs ci-dessous pour obtenir votre nouveau lieu");
			labelX = new JLabel("Latitude : ");
			labelY = new JLabel("Longitude : ");
		} else {
			txt = new JLabel("Entrez les coordonnées X et Y du nouveau point");
			labelX = new JLabel("X : ");
			labelY = new JLabel("Y : ");
		}
		
		this.tfCoordY = new JTextField(5);
		this.tfCoordX = new JTextField(5);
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
		panneau.add(txt, gc);

		gc.gridwidth = 1;
		gc.gridy = 1;
		panneau.add(labelX, gc);

		gc.gridx = 1;
		gc.fill = GridBagConstraints.HORIZONTAL;
		panneau.add(this.tfCoordX, gc);

		gc.fill = GridBagConstraints.NONE;
		gc.gridy = 2;
		gc.gridx = 0;
		panneau.add(labelY, gc);

		gc.fill = GridBagConstraints.HORIZONTAL;
		gc.gridx = 1;
		panneau.add(this.tfCoordY, gc);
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
				this.coordX = this.getCoordX();
				this.coordY = this.getCoordY();
				this.confirmed = true;
				this.dispose();
			} catch (NumberFormatException ex) {
				String errorMsg = isGeo ? 
						"Latitude ou longitude invalide.\nVoulez-vous réessayer ?" :
						"Coordonnée X ou Y invalide.\nVoulez-vous réessayer ?";
						
				int retry = JOptionPane.showConfirmDialog(this,
						errorMsg, "Erreur de saisie",
						JOptionPane.YES_NO_OPTION, JOptionPane.ERROR_MESSAGE);

				if (retry == JOptionPane.YES_OPTION) {
					new AjouterPoint(this.fenetreParent, this.isGeo);
				} else if (retry == JOptionPane.NO_OPTION) {
					this.dispose();
				}
			}
		});
	}

	private double getCoordX() throws NumberFormatException {
		return Double.parseDouble(tfCoordX.getText().trim());
	}

	private double getCoordY() throws NumberFormatException {
		return Double.parseDouble(tfCoordY.getText().trim());
	}

	// Méthodes d'accès avec noms spécifiques pour la rétrocompatibilité
	public double getLongSaisi() {
		return coordY;
	}

	public double getLatSaisi() {
		return coordX;
	}
	
	// Nouvelles méthodes plus génériques
	public double getXCoordinate() {
		return coordX;
	}
	
	public double getYCoordinate() {
		return coordY;
	}

	public boolean isConfirmed() {
		return confirmed;
	}
}
