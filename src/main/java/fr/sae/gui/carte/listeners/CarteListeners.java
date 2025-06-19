package fr.sae.gui.carte.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import fr.sae.gui.carte.Carte;

public class CarteListeners implements ActionListener {

    private final Carte carte;

    public CarteListeners(Carte carte) {
        this.carte = carte;
        carte.getCmdAdd().addActionListener(this);
        carte.getTypecarte().addActionListener(this);
        carte.getCmdClear().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    	Object source = e.getSource();
        if (source == carte.getCmdAdd()) {
        	 carte.ajouterPoint();
        } else if (source == carte.getCmdClear()) {
        	 carte.clearWayPoint();
        } else if (source == carte.getTypecarte()) {
        	carte.comboMapTypeActionPerformed();
        }
    }

}
