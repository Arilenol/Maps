package fr.sae.gui.dialogs;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.TextField;
import java.io.File;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.WindowConstants;

import fr.sae.gui.PageTravail;

@SuppressWarnings("serial")
public class EnregistrerDialog extends JDialog {

	public enum TypeEnregistrement {
		CSV, TXT
	}
	
	private static final String POLICE = "Segoe UI";  
	private JRadioButton choixTxt;
	private JRadioButton choixCsv;
	private TextField chemin;   
	private JButton parcourir;  
	private JButton ok;
	private TypeEnregistrement choix = null; 
	

	public EnregistrerDialog(JFrame parent) {
		super(parent, "Enregistrement du fichier", true);
		setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

		initComposants();
		initEcouteurs();
		this.setResizable(false);
		this.pack();
		this.setLocationRelativeTo(parent);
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

		gc.gridx = 0;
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
		parcourir.addActionListener(e -> {
		    // Crée un sélecteur de fichier en mode sauvegarde
		    JFileChooser chooser = new JFileChooser();
		    chooser.setDialogTitle("Où enregistrer le fichier ?");
		    chooser.setDialogType(JFileChooser.SAVE_DIALOG);

		    // Extension par défaut
		    if (choixTxt.isSelected()) {
		        chooser.setSelectedFile(new File("nouveau.txt"));
		    } else if (choixCsv.isSelected()) {
		        chooser.setSelectedFile(new File("nouveau.csv"));
		    }

		    // Affiche le dialogue
		    int res = chooser.showSaveDialog(this);

		    // Si OK cliqué
		    if (res == JFileChooser.APPROVE_OPTION) {
		        File fichierChoisi = chooser.getSelectedFile();
		        chemin.setText(fichierChoisi.getAbsolutePath());
		        autoriseOk();
		    }
		});
		
		this.ok.addActionListener(e -> {
			if (choixTxt.isSelected()) {
				this.choix= TypeEnregistrement.TXT;
			} else {
				this.choix = TypeEnregistrement.CSV;
			} 
			PageTravail.setSaved(false);
			this.dispose();
		});

	}

	private void autoriseOk() {
	    boolean formatChoisi = choixTxt.isSelected() || choixCsv.isSelected();
	    boolean cheminChoisi = !chemin.getText().trim().isEmpty();
	    ok.setEnabled(formatChoisi && cheminChoisi);
	}

	public TextField getChemin() {
		return chemin;
	}

	public TypeEnregistrement getChoix() {
		return choix;
	}
}
