package fr.sae.gui.dialogs;


import java.awt.BorderLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

import fr.sae.app.Region;
import fr.sae.app.Ville3D;
import fr.sae.app.utils.CoordoneesAleatoires;

@SuppressWarnings("serial")
public class FenetreRegionDialog extends JDialog {

    private final ArrayList<Region> liste = new ArrayList<>();
    private transient ArrayList<Ville3D> tabResultat = new ArrayList<>();

    public FenetreRegionDialog(Frame parent) {
        super(parent, "Choisissez une région", true);
        setSize(400, 300);
        creerRegions();
        initialiserInterface();
        setLocationRelativeTo(parent);
    }

    private void creerRegions() {
        liste.add(new Region("Lyon", 4569, 4580, 479, 490));
        liste.add(new Region("Paris", 4864, 4889, 214, 243));
        liste.add(new Region("France", 4240, 5120, -52, 600));
        liste.add(new Region("Europe", 3625, 5600, -1000, 2600));
        liste.add(new Region("Asie", 1500, 6800, 4400,18000));
        liste.add(new Region("Afrique", -3500, 3000, -1400, 3100));
        liste.add(new Region("Océanie", -4700, 500, 9200, 14700));
        liste.add(new Region("Amérique du Nord", 1400, 8000, -14500, -2400));
        liste.add(new Region("Amérique du Sud", -5100, 900, -7700, -4000));
        liste.add(new Region("Ajouter une région personnalisée...", 0, 0, 0, 0));
    }

    private void initialiserInterface() {
        Region[] regionsArray = liste.toArray(new Region[0]);
        JList<Region> jList = new JList<>(regionsArray);
        jList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        jList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int index = jList.locationToIndex(e.getPoint());
                if (index >= 0) {
                    Region region = regionsArray[index];

                    // Si ajout personnalisé
                    if (region.getNom_region().startsWith("Ajouter")) {
                        JTextField latMin = new JTextField();
                        JTextField latMax = new JTextField();
                        JTextField lonMin = new JTextField();
                        JTextField lonMax = new JTextField();
                        JTextField nom = new JTextField();

                        JPanel inputPanel = new JPanel(new GridLayout(5, 2));
                        inputPanel.add(new JLabel("Nom de la région :"));
                        inputPanel.add(nom);
                        inputPanel.add(new JLabel("Latitude min :"));
                        inputPanel.add(latMin);
                        inputPanel.add(new JLabel("Latitude max :"));
                        inputPanel.add(latMax);
                        inputPanel.add(new JLabel("Longitude min :"));
                        inputPanel.add(lonMin);
                        inputPanel.add(new JLabel("Longitude max :"));
                        inputPanel.add(lonMax);

                        int res = JOptionPane.showConfirmDialog(null, inputPanel, "Nouvelle région", JOptionPane.OK_CANCEL_OPTION);
                        if (res == JOptionPane.OK_OPTION) {
                            try {
                                Region r = new Region(
                                    nom.getText(),
                                    Integer.parseInt(latMin.getText()),
                                    Integer.parseInt(latMax.getText()),
                                    Integer.parseInt(lonMin.getText()),
                                    Integer.parseInt(lonMax.getText())
                                );
                                region = r;
                            } catch (NumberFormatException ex) {
                                JOptionPane.showMessageDialog(null, "Entrée invalide.");
                                return;
                            }
                        } else {
                            return;
                        }
                    }

                    // Demander le nombre de lieux
                    String input = JOptionPane.showInputDialog("Combien de lieux voulez-vous générer ?");
                    try {
                        int nb_lieux = Integer.parseInt(input);
                        if (nb_lieux <= 0) {
                            JOptionPane.showMessageDialog(null, "Veuillez entrer un nombre positif.");
                            return;
                        }

                        tabResultat.clear();
                        for (int i = 0; i < nb_lieux; i++) {
                            tabResultat.add(CoordoneesAleatoires.CoordoneesAleatoires3D(
                                    tabResultat,
                                    region.getLatitude_min(),
                                    region.getLatitude_max(),
                                    region.getLongitude_min(),
                                    region.getLongitude_max()));
                        }

                        dispose(); // Ferme la fenêtre

                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Entrée invalide.");
                    }
                }
            }
        });

        add(new JScrollPane(jList), BorderLayout.CENTER);
    }

    public List<Ville3D> getResult() {
        return tabResultat;
    }
}