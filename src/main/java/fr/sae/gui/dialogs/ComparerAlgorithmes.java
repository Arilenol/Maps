package fr.sae.gui.dialogs;


import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import java.awt.*;
import javax.swing.UIManager;
import javax.swing.Icon;
import java.awt.event.ItemListener;


/**
 * Boîte de dialogue permettant de sélectionner des algorithmes à comparer
 */
@SuppressWarnings("serial")
public class ComparerAlgorithmes extends JDialog {
    
    private JCheckBox checkBox1, checkBox2, checkBox3, checkBox4;
    private JButton btnValider;
    private JPanel panneauPrincipal, panneauCheckbox, panneauBouton;
    private JLabel lblTitre;
    
    /**
     * Constructeur sans paramètres
     */
    public ComparerAlgorithmes() {
        this(null, true);
    }
    
    /**
     * Constructeur avec paramètres
     * @param parent la fenêtre parente
     * @param modal si la boîte de dialogue est modale
     */
    public ComparerAlgorithmes(Frame parent, boolean modal) {
        super(parent, "Comparaison des algorithmes", modal);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        
        initialiserComposants();
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private void initialiserComposants() {
        initPanneaux();
        initCheckboxes();
        initBoutons();
        initListeners();
        
        setContentPane(panneauPrincipal);
        setSize(400, 250);
        pack();
    }
    
    private void initPanneaux() {
        panneauPrincipal = new JPanel(new BorderLayout(10, 10));
        panneauPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JPanel panneauTitre = new JPanel(new FlowLayout(FlowLayout.CENTER));
        lblTitre = new JLabel("Veuillez sélectionner au moins 2 algorithmes");
        lblTitre.setFont(new Font("Arial", Font.BOLD, 14));
        panneauTitre.add(lblTitre);
        
        panneauCheckbox = new JPanel(new GridLayout(4, 1, 5, 5));
        panneauCheckbox.setBorder(BorderFactory.createTitledBorder("Algorithmes disponibles"));
        
        panneauBouton = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        panneauPrincipal.add(panneauTitre, BorderLayout.NORTH);
        panneauPrincipal.add(panneauCheckbox, BorderLayout.CENTER);
        panneauPrincipal.add(panneauBouton, BorderLayout.SOUTH);
    }
    
    private void initCheckboxes() {
        checkBox1 = new JCheckBox("Algorithme 1 : Algorithme Circuit Aléatoire");
        checkBox2 = new JCheckBox("Algorithme 2 - Algorithme par insertion");
        checkBox3 = new JCheckBox("Algorithme 3 - Algorithme Glouton");
        checkBox4 = new JCheckBox("Algorithme 4 - Algorithme personnel");
        
        panneauCheckbox.add(checkBox1);
        panneauCheckbox.add(checkBox2);
        panneauCheckbox.add(checkBox3);
        panneauCheckbox.add(checkBox4);
    }
    
    private void initBoutons() {
        btnValider = new JButton("Valider");
        btnValider.setEnabled(false);
        panneauBouton.add(btnValider);
    }
    
    private void initListeners() {
        ItemListener ecouteurCheckbox = e -> verifierNombreSelections();
        
        checkBox1.addItemListener(ecouteurCheckbox);
        checkBox2.addItemListener(ecouteurCheckbox);
        checkBox3.addItemListener(ecouteurCheckbox);
        checkBox4.addItemListener(ecouteurCheckbox);
        
        btnValider.addActionListener(e -> afficherResultats());
    }
    
    private void verifierNombreSelections() {
        int compteur = 0;
        if (checkBox1.isSelected()) compteur++;
        if (checkBox2.isSelected()) compteur++;
        if (checkBox3.isSelected()) compteur++;
        if (checkBox4.isSelected()) compteur++;
        
        btnValider.setEnabled(compteur >= 2);
    }
    
    private void afficherResultats() {
        JPanel panneauConfirmation = new JPanel(new BorderLayout(10, 10));
        panneauConfirmation.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel labelTitre = new JLabel("Algorithmes sélectionnés:", JLabel.CENTER);
        labelTitre.setFont(new Font("Arial", Font.BOLD, 14));
        labelTitre.setForeground(new Color(51, 102, 153));
        
        JPanel panneauOptions = new JPanel(new GridLayout(0, 1, 5, 5));
        panneauOptions.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10));
        
        StringBuilder optionsSelectionnees = new StringBuilder();
        
        if (checkBox1.isSelected()) {
            panneauOptions.add(new JLabel("• Algorithme 1 : Algorithme Circuit Aléatoire"));
            optionsSelectionnees.append("Algorithme 1 : Algorithme Circuit Aléatoire\n");
        }
        if (checkBox2.isSelected()) {
            panneauOptions.add(new JLabel("• Algorithme 2 - Algorithme par insertion"));
            optionsSelectionnees.append("Algorithme 2 - Algorithme par insertion\n");
        }
        if (checkBox3.isSelected()) {
            panneauOptions.add(new JLabel("• Algorithme 3 - Algorithme Glouton"));
            optionsSelectionnees.append("Algorithme 3 - Algorithme Glouton\n");
        }
        if (checkBox4.isSelected()) {
            panneauOptions.add(new JLabel("• Algorithme 4 - Algorithme personnel"));
            optionsSelectionnees.append("Algorithme 4 - Algorithme personnel\n");
        }
        
        JLabel labelConfirmation = new JLabel("Voulez-vous confirmer ces choix?", JLabel.CENTER);
        labelConfirmation.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        panneauConfirmation.add(labelTitre, BorderLayout.NORTH);
        panneauConfirmation.add(panneauOptions, BorderLayout.CENTER);
        panneauConfirmation.add(labelConfirmation, BorderLayout.SOUTH);
        
        Icon icone = UIManager.getIcon("OptionPane.informationIcon");
        JLabel labelIcone = new JLabel(icone);
        labelIcone.setHorizontalAlignment(JLabel.CENTER);
        
        JPanel panneauPrincipalConfirmation = new JPanel(new BorderLayout(15, 0));
        panneauPrincipalConfirmation.add(labelIcone, BorderLayout.WEST);
        panneauPrincipalConfirmation.add(panneauConfirmation, BorderLayout.CENTER);
        
        int confirmation = JOptionPane.showConfirmDialog(
            this, 
            panneauPrincipalConfirmation, 
            "Confirmation des choix",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );
        
        if (confirmation == JOptionPane.YES_OPTION) {
            System.out.println("Algorithmes sélectionnés:");
            System.out.println(optionsSelectionnees.toString());
            dispose();
        }
    }
    
    /**
     * Retourne un tableau indiquant quels algorithmes sont sélectionnés
     * @return tableau de booléens où chaque élément correspond à un algorithme
     */
    public boolean[] getAlgorithmesSelectionnes() {
        return new boolean[] {
            checkBox1.isSelected(),
            checkBox2.isSelected(),
            checkBox3.isSelected(),
            checkBox4.isSelected()
        };
    }
}
