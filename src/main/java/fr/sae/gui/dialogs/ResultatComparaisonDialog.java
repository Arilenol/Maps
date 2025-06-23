package fr.sae.gui.dialogs;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville;
import fr.sae.app.Ville2D;
import fr.sae.app.Ville3D;
import fr.sae.app.utils.AlgoGloutonUniversel;
import fr.sae.app.utils.AlgoInsert;
import fr.sae.app.utils.AlgoRandomCircuit;

/**
 * Dialogue qui affiche les résultats de la comparaison des algorithmes
 * de résolution du problème du voyageur de commerce.
 */

public class ResultatComparaisonDialog extends JDialog {

    private static final String[] NOMS_ALGORITHMES = {
            "Circuit Aléatoire", "Insertion", "Glouton", "Personnel"
    };
    private static final String[] CRITERES = {
            "Temps d'exécution (ms)", "Distance totale (km)", "Nombre de villes"
    };
    private TableauVilles tableauVilles;
    private boolean[] algorithmesSelectionnes;
    private List<ResultatAlgorithme> resultats;

    /**
     * Constructeur du dialogue de résultats
     *
     * @param parent Fenêtre parente
     * @param algorithmesSelectionnes Tableau indiquant quels algorithmes ont été sélectionnés
     * @param tableauVilles Données des villes
     */
    public ResultatComparaisonDialog(Frame parent, boolean[] algorithmesSelectionnes, TableauVilles tableauVilles) {
        super(parent, "Résultats de comparaison des algorithmes", true);
        this.algorithmesSelectionnes = algorithmesSelectionnes;
        this.tableauVilles = tableauVilles;
        this.resultats = new ArrayList<>();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initComposants();
        executerAlgorithmes();
        afficherResultats();
        setSize(800, 600);
        setLocationRelativeTo(parent);
        setVisible(true);
    }

    /**
     * Initialise les composants de base de l'interface
     */
    private void initComposants() {
        setLayout(new BorderLayout(10, 10));
        JPanel panneauTitre = new JPanel();
        JLabel titre = new JLabel("Comparaison des performances des algorithmes", SwingConstants.CENTER);
        panneauTitre.add(titre);
        add(panneauTitre, BorderLayout.NORTH);
        JPanel panneauBouton = new JPanel();
        JButton btnFermer = new JButton("Fermer");
        btnFermer.addActionListener(e -> dispose());
        panneauBouton.add(btnFermer);
        add(panneauBouton, BorderLayout.SOUTH);
    }

    /**
     * Exécute les algorithmes sélectionnés et stocke leurs résultats
     */
    private void executerAlgorithmes() {
        for (int i = 0; i < algorithmesSelectionnes.length; i++) {
            if (algorithmesSelectionnes[i]) {
                ResultatAlgorithme resultat = new ResultatAlgorithme();
                resultat.nomAlgorithme = NOMS_ALGORITHMES[i];
                try {
                    switch (i) {
                        case 0: // Random
                            execAlgoCircuitAleatoire(resultat);
                            break;

                        case 1: // Insertion
                            execAlgoInsertion(resultat);
                            break;

                        case 2: // Glouton
                            execAlgoGlouton(resultat);
                            break;

                        case 3: // Personnel (utilise Insertion pour l'instant)
                            execAlgoPersonnel(resultat);
                            break;
                    }
                } catch (Exception e) {
                    resultat.tempsExecution = -1;
                    resultat.distanceTotale = -1;
                    resultat.nombreVilles = 0;
                    resultat.parcours = "Erreur: " + e.getClass().getSimpleName() + " - " + e.getMessage();
                    System.err.println("Erreur lors de l'exécution de l'algorithme " + resultat.nomAlgorithme + ": " + e.getMessage());
                    e.printStackTrace();
                }
                resultats.add(resultat);
            }
        }
    }

    /**
     * Exécute l'algorithme de circuit aléatoire
     */
    private void execAlgoCircuitAleatoire(ResultatAlgorithme resultat) {
        try {
            AlgoRandomCircuit algoRandom = new AlgoRandomCircuit(tableauVilles);
            List<Ville> circuit = algoRandom.getCircuit();

            if (circuit == null) {
                throw new NullPointerException("Le circuit retourné est null");
            }
            resultat.tempsExecution = algoRandom.getTempsExecution();
            resultat.distanceTotale = algoRandom.getDistanceTotale();
            resultat.nombreVilles = algoRandom.getNombreVilles();
            resultat.parcours = formatParcours(circuit);
            resultat.circuit = new ArrayList<>(circuit);
        } catch (Exception e) {
            System.err.println("Erreur avec l'algorithme Circuit Aléatoire: " + e.getMessage());
            e.printStackTrace();
            resultat.tempsExecution = -1;
            resultat.distanceTotale = -1;
            resultat.nombreVilles = tableauVilles.getTableauVille().size();
            resultat.parcours = "Erreur: " + e.getClass().getSimpleName() + " - " + e.getMessage();
        }
    }


    private void execAlgoInsertion(ResultatAlgorithme resultat) {
        AlgoInsert algoInsert = new AlgoInsert(tableauVilles);
        resultat.tempsExecution = algoInsert.getTempsExecution();
        resultat.distanceTotale = algoInsert.getDistanceTotale();
        resultat.nombreVilles = algoInsert.getNombreVilles();
        resultat.parcours = formatParcours(algoInsert.getCircuit().getVilles());
        resultat.circuit = new ArrayList<>(algoInsert.getCircuit().getVilles());
    }

    private void execAlgoGlouton(ResultatAlgorithme resultat) {
        AlgoGloutonUniversel algoGlouton = new AlgoGloutonUniversel(tableauVilles);
        resultat.tempsExecution = algoGlouton.getTempsExecution();
        resultat.distanceTotale = algoGlouton.getDistanceTotale();
        resultat.nombreVilles = algoGlouton.getNombreVilles();
        resultat.parcours = formatParcours(algoGlouton.getCircuit().getVilles());
        resultat.circuit = new ArrayList<>(algoGlouton.getCircuit().getVilles());
    }

    private void execAlgoPersonnel(ResultatAlgorithme resultat) {
        AlgoInsert algoPersonnel = new AlgoInsert(tableauVilles);
        resultat.tempsExecution = algoPersonnel.getTempsExecution();
        resultat.distanceTotale = algoPersonnel.getDistanceTotale();
        resultat.nombreVilles = algoPersonnel.getNombreVilles();
        resultat.parcours = formatParcours(algoPersonnel.getCircuit().getVilles());
        resultat.circuit = new ArrayList<>(algoPersonnel.getCircuit().getVilles());
    }

    private String formatParcours(List<Ville> villes) {
        if (villes == null) {
            return "Circuit invalide (null)";
        }

        if (villes.isEmpty()) {
            return "Circuit vide";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Math.min(villes.size(), 5); i++) {
            Ville ville = villes.get(i);
            if (ville == null) {
                sb.append(i > 0 ? " → " : "").append("NULL");
                continue;
            }

            if (i > 0) sb.append(" → ");
            sb.append("ID").append(ville.getId());
        }

        if (villes.size() > 5) {
            sb.append(" → ...");
        }

        return sb.toString();
    }

    private void afficherResultats() {
        JPanel panneauCentral = new JPanel(new BorderLayout(10, 10));

        // TABLEAU DE RESULTATS
        String[] colonnes = new String[resultats.size() + 1];
        colonnes[0] = "Critères";
        for (int i = 0; i < resultats.size(); i++) {
            colonnes[i + 1] = resultats.get(i).nomAlgorithme;
        }
        String[][] donnees = new String[CRITERES.length][resultats.size() + 1];
        for (int i = 0; i < CRITERES.length; i++) {
            donnees[i][0] = CRITERES[i];

            for (int j = 0; j < resultats.size(); j++) {
                ResultatAlgorithme resultat = resultats.get(j);
                switch (i) {
                    case 0: // Temps d'exécution
                        donnees[i][j + 1] = resultat.tempsExecution >= 0 ?
                                resultat.tempsExecution + " ms" : "N/A";
                        break;
                    case 1: // Distance totale
                        donnees[i][j + 1] = resultat.distanceTotale >= 0 ?
                                String.format("%.2f", resultat.distanceTotale) : "N/A";
                        break;
                    case 2: // Nombre de villes
                        donnees[i][j + 1] = String.valueOf(resultat.nombreVilles);
                        break;
                }
            }
        }
        DefaultTableModel model = new DefaultTableModel(donnees, colonnes) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.setRowHeight(25);
        table.getColumnModel().getColumn(0).setPreferredWidth(150);

        for (int i = 1; i < colonnes.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(120);
        }

        table.getColumnModel().getColumn(0).setCellRenderer((table1, value, isSelected, hasFocus, row, column) -> {
            JLabel label = new JLabel(value.toString());
            label.setFont(new Font("SansSerif", Font.BOLD, 12));
            label.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 5));
            label.setOpaque(true);
            label.setBackground(isSelected ? table1.getSelectionBackground() : table1.getBackground());
            return label;
        });
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Résultats détaillés"));

        // --- LISTES DES PARCOURS ---

        // Création d'un panneau pour les listes de parcours
        JPanel panneauCircuits = new JPanel(new GridLayout(1, resultats.size(), 5, 5));

        // Créer une liste pour chaque algorithme sélectionné
        for (int i = 0; i < resultats.size(); i++) {
            ResultatAlgorithme resultat = resultats.get(i);

            // Création de la liste et de son modèle
            DefaultListModel<String> modeleCircuit = new DefaultListModel<>();
            JList<String> listeCircuit = new JList<>(modeleCircuit);
            listeCircuit.setFont(new Font("Monospaced", Font.PLAIN, 12));

            // Remplissage de la liste
            remplirListeCircuit(modeleCircuit, resultat);

            // Création du JScrollPane pour la liste
            JScrollPane scrollPaneCircuit = new JScrollPane(listeCircuit);
            scrollPaneCircuit.setBorder(BorderFactory.createTitledBorder("Circuit: " + resultat.nomAlgorithme));

            // Ajout au panneau des circuits
            panneauCircuits.add(scrollPaneCircuit);
        }

        // Ajout d'un JScrollPane pour permettre le défilement horizontal
        JScrollPane scrollPaneCircuits = new JScrollPane(panneauCircuits);
        scrollPaneCircuits.setBorder(BorderFactory.createTitledBorder("Parcours des algorithmes"));
        scrollPaneCircuits.setPreferredSize(new Dimension(0, 180));

        // Ajout des composants au panneau central
        panneauCentral.add(scrollPane, BorderLayout.CENTER);
        panneauCentral.add(scrollPaneCircuits, BorderLayout.SOUTH);

        // Ajout du panneau central à la fenêtre
        add(panneauCentral, BorderLayout.CENTER);

        // Ajout du panneau d'informations à droite
        ajouterPanneauInfos();
    }

    /**
     * Remplit une liste avec les détails du circuit d'un algorithme
     */
    private void remplirListeCircuit(DefaultListModel<String> modeleCircuit, ResultatAlgorithme resultat) {
        try {
            if (resultat.parcours.startsWith("Erreur")) {
                modeleCircuit.addElement(resultat.parcours);
            } else if (resultat.circuit != null) {
                List<Ville> villes = resultat.circuit;

                for (int i = 0; i < villes.size(); i++) {
                    Ville ville = villes.get(i);
                    if (ville instanceof Ville2D) {
                        Ville2D v2d = (Ville2D) ville;
                        modeleCircuit.addElement(String.format("ID: %d [x=%.2f, y=%.2f]",
                                ville.getId(), v2d.getX(), v2d.getY()));
                    } else if (ville instanceof Ville3D) {
                        Ville3D v3d = (Ville3D) ville;
                        modeleCircuit.addElement(String.format("ID: %d [lat=%.6f, lon=%.6f]",
                                ville.getId(), v3d.getLatitude(), v3d.getLongitude()));
                    } else {
                        modeleCircuit.addElement(String.format("ID: %d [type inconnu]", ville.getId()));
                    }
                }
            } else {
                modeleCircuit.addElement("Aucun circuit disponible.");
            }
        } catch (Exception e) {
            modeleCircuit.addElement("Erreur lors de l'affichage du circuit: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Ajoute le panneau d'informations à droite de la fenêtre
     */
    private void ajouterPanneauInfos() {
        JPanel panneauInfos = new JPanel(new GridBagLayout());
        panneauInfos.setBorder(BorderFactory.createTitledBorder("Informations"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        panneauInfos.add(new JLabel("Nombre d'algorithmes comparés : " + resultats.size()), gbc);
        gbc.gridy = 1;
        panneauInfos.add(new JLabel("Nombre de villes : " + tableauVilles.getTableauVille().size()), gbc);
        gbc.gridy = 2;
        panneauInfos.add(new JLabel("Type de coordonnées : " + tableauVilles.getTypeCoordonnees()), gbc);
        ResultatAlgorithme plusRapide = trouverAlgorithmePlusRapide();
        if (plusRapide != null) {
            gbc.gridy = 3;
            panneauInfos.add(new JLabel("Plus rapide : " + plusRapide.nomAlgorithme +
                    " (" + plusRapide.tempsExecution + " ms)"), gbc);
        }
        ResultatAlgorithme meilleureDistance = trouverAlgorithmeMeilleureDistance();
        if (meilleureDistance != null) {
            gbc.gridy = 4;
            panneauInfos.add(new JLabel("Meilleure distance : " + meilleureDistance.nomAlgorithme +
                    " (" + String.format("%.2f", meilleureDistance.distanceTotale) + ")"), gbc);
        }
        add(panneauInfos, BorderLayout.EAST);
    }

    private ResultatAlgorithme trouverAlgorithmePlusRapide() {
        ResultatAlgorithme plusRapide = null;
        long meilleurTemps = Long.MAX_VALUE;

        for (ResultatAlgorithme algo : resultats) {
            if (algo.tempsExecution >= 0 && algo.tempsExecution < meilleurTemps) {
                meilleurTemps = algo.tempsExecution;
                plusRapide = algo;
            }
        }

        return plusRapide;
    }

    private ResultatAlgorithme trouverAlgorithmeMeilleureDistance() {
        ResultatAlgorithme meilleur = null;
        double meilleureDistance = Double.MAX_VALUE;

        for (ResultatAlgorithme algo : resultats) {
            if (algo.distanceTotale >= 0 && algo.distanceTotale < meilleureDistance) {
                meilleureDistance = algo.distanceTotale;
                meilleur = algo;
            }
        }

        return meilleur;
    }


    private static class ResultatAlgorithme {
        String nomAlgorithme;
        long tempsExecution;
        double distanceTotale;
        int nombreVilles;
        String parcours;
        List<Ville> circuit;
    }
}