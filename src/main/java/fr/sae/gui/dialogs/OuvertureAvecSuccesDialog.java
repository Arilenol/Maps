package fr.sae.gui.dialogs;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;

/**
 * Une boîte de dialogue modale affichée lorsqu'un fichier a été ouvert avec
 * succès. Elle informe l'utilisateur du succès de l'opération et propose un
 * bouton "OK" pour fermer la fenêtre.
 * 
 * <p>
 * La boîte de dialogue est centrée par rapport à sa fenêtre parente et utilise
 * un layout simple avec un message en haut et un bouton en bas.
 * </p>
 * 
 * 
 */
@SuppressWarnings("serial")
public class OuvertureAvecSuccesDialog extends JDialog {

	private JLabel information;
	private JButton ok;

	public OuvertureAvecSuccesDialog(JFrame parents) {
		super(parents, "Succès", true);
		this.setSize(400, 200);
		this.setLocationRelativeTo(parents);

		this.information = new JLabel("Votre fichier a été ouvert avec succès");
		this.ok = new JButton("OK");
		this.ok.addActionListener(e -> this.dispose());

		this.setLayout(new BorderLayout());
		this.add(this.information, BorderLayout.NORTH);
		this.add(this.ok, BorderLayout.SOUTH);
		this.setVisible(true);
	}
}
