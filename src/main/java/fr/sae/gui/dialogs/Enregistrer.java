package fr.sae.gui.dialogs;

import java.awt.Color;
import java.awt.FileDialog;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.TextField;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.WindowConstants;

@SuppressWarnings("serial")
public class Enregistrer extends JDialog {

	private static final String POLICE = "Segoe UI";  
	private JRadioButton choixTxt;
	private JRadioButton choixCsv;
	private TextField nomFichier;
	private TextField chemin;   
	private JButton parcourir;  
	private JButton ok;

	public Enregistrer(JFrame parent) {
		super(parent, "Enregistrement du fichier", true);
		setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

		initComposants();
		initEcouteurs();
		setResizable(false);
		pack();
		setLocationRelativeTo(parent);
		setVisible(true);
	}

	private void initComposants() {
		// Fonts et couleurs modernes
		Font fontLabel = new Font(POLICE, Font.PLAIN, 14);
		Font fontTitre = new Font(POLICE, Font.BOLD, 16);
		Font fontBouton = new Font(POLICE, Font.BOLD, 13);

		JLabel titre = new JLabel("Enregistrement du fichier");
		titre.setFont(fontTitre);
		titre.setForeground(new Color(30, 30, 30));

		JLabel formatLabel = new JLabel("Choisissez un format :");
		formatLabel.setFont(fontLabel);

		JLabel nomLabel = new JLabel("Nom du fichier :");
		nomLabel.setFont(fontLabel);

		this.choixTxt = new JRadioButton("Texte (.txt)");
		this.choixCsv = new JRadioButton("CSV (.csv)");
	    JLabel cheminLabel = new JLabel("Emplacement :");
	    cheminLabel.setFont(fontLabel);
		this.choixTxt.setFont(fontLabel);
		this.choixCsv.setFont(fontLabel);
		this.choixTxt.setBackground(Color.WHITE);
		this.choixCsv.setBackground(Color.WHITE);

	    this.chemin = new TextField(18);
	    this.chemin.setFont(fontLabel);
	    this.chemin.setEditable(false);          
	    this.parcourir = new JButton("Parcourir…");
	    this.parcourir.setFont(fontBouton);

		ButtonGroup groupe = new ButtonGroup();
		groupe.add(choixTxt);
		groupe.add(choixCsv);

		this.nomFichier = new TextField(20);
		this.nomFichier.setFont(fontLabel);

		this.ok = new JButton("OK");
		this.ok.setFont(fontBouton);
		this.ok.setEnabled(false);

		// Panneau principal
		JPanel panel = new JPanel(new GridBagLayout());
		panel.setBackground(Color.WHITE);
		GridBagConstraints gc = new GridBagConstraints();
		gc.insets = new Insets(10, 10, 10, 10);
		gc.anchor = GridBagConstraints.WEST;
		gc.fill = GridBagConstraints.HORIZONTAL;
		gc.weightx = 1;

		gc.gridx = 0;
		gc.gridy = 0;
		gc.gridwidth = 2;
		gc.anchor = GridBagConstraints.CENTER;
		panel.add(titre, gc);

		gc.gridy++;
		gc.anchor = GridBagConstraints.WEST;
		panel.add(formatLabel, gc);

		gc.gridy++;
		gc.gridwidth = 1;
		panel.add(choixTxt, gc);
		gc.gridx = 1;
		panel.add(choixCsv, gc);

		gc.gridy++;
		gc.gridx = 0;
		gc.gridwidth = 2;
		panel.add(nomLabel, gc);

		gc.gridy++;
		panel.add(nomFichier, gc);
		
	    gc.gridy++;
	    gc.gridwidth = 1;
	    panel.add(cheminLabel, gc);

	    gc.gridx = 1;
	    panel.add(chemin, gc);

	    gc.gridx = 2;
	    gc.fill  = GridBagConstraints.NONE;
	    panel.add(parcourir, gc);

		gc.gridy++;
		gc.anchor = GridBagConstraints.CENTER;
		panel.add(ok, gc);

		this.setContentPane(panel);
	}

	private void initEcouteurs() {
		// Écouteur pour les boutons radio
		choixTxt.addActionListener(e -> autoriseOk());
		choixCsv.addActionListener(e -> autoriseOk());

		// Quand le texte change
		nomFichier.addTextListener(e -> autoriseOk());
		
		parcourir.addActionListener(e -> {
		    // Ouverture du FileDialog  
		    FileDialog fd = new FileDialog(this, "Où enregistrer le fichier ?", FileDialog.SAVE);

		    // Extension par défaut selon le format choisi
		    if (choixTxt.isSelected()) {
		        fd.setFile("nouveau.txt");
		    } else if (choixCsv.isSelected()) {
		        fd.setFile("nouveau.csv");
		    }

		    // Affiche le dialogue natif
		    fd.setVisible(true);

		    // Si l’utilisateur n’a pas cliqué sur « Annuler », getFile() != null
		    if (fd.getFile() != null) {
		        String fullPath = fd.getDirectory() + fd.getFile();
		        chemin.setText(fullPath);
		        autoriseOk();
		    }
		});
		
		this.ok.addActionListener(e -> {
			
		});

	}

	private void autoriseOk() {
	    boolean formatChoisi = choixTxt.isSelected() || choixCsv.isSelected();
	    boolean nomRempli    = !nomFichier.getText().trim().isEmpty();
	    boolean cheminChoisi = !chemin.getText().trim().isEmpty();
	    ok.setEnabled(formatChoisi && nomRempli && cheminChoisi);
	}

}
