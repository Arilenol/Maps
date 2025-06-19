package fr.sae.app;

import java.awt.BorderLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;

import fr.sae.app.utils.CoordoneesAleatoires;

@SuppressWarnings("serial")
public class FenetreRegion extends JFrame {

    private final ArrayList<Region> liste = new ArrayList<>();

    public FenetreRegion() {
        super("Choisissez une région");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        this.setVisible(true);
        creerRegions();
        initialiserInterface();
        this.pack();
        this.setLocationRelativeTo(null);
    }

    private void creerRegions() {
        liste.add(new Region("Lyon", 4569, 4580, 479, 490));
        liste.add(new Region("Paris", 4864, 4889, 214, 243));
        liste.add(new Region("France", 4240, 5120, -52, 86));
        liste.add(new Region("Europe", 3500, 7200, -250, 800));
        liste.add(new Region("Asie", 1000, 8100, 600, 1500));
        liste.add(new Region("Afrique", -350, 3800, -200, 520));
        liste.add(new Region("Océanie", -450, 1000, 1100, 1800));
        liste.add(new Region("Amérique du Nord", 1000, 7300, -1700, -500));
        liste.add(new Region("Amérique du Sud", -600, 1200, -850, -300));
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
                    String input = JOptionPane.showInputDialog("Combien de lieux voulez-vous générer ?");
                    try {
                        int nb_lieux = Integer.parseInt(input);
                        if (nb_lieux <= 0) {
                            JOptionPane.showMessageDialog(null, "Veuillez entrer un nombre positif.");
                            return;
                        }

                        ArrayList<Ville3D> tab = new ArrayList<>();

                        for (int i = 0; i < nb_lieux; i++) {
                            tab.add(CoordoneesAleatoires.CoordoneesAleatoires3D(
                                    tab,
                                    region.getLatitude_min(),
                                    region.getLatitude_max(),
                                    region.getLongitude_min(),
                                    region.getLongitude_max()));
                        }

                        System.out.println("Points générés pour la région : " + region.getNom_region());
                        for (Ville3D ville : tab) {
                            System.out.println(ville);
                        }

                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Entrée invalide.");
                    }
                }
            }
        });

        add(new JScrollPane(jList), BorderLayout.CENTER);
    }
}
