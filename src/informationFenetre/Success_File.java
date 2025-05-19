package informationFenetre;

import java.awt.BorderLayout;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Success_File extends JDialog {

	private JLabel information;
	private JButton ok;
	
	public Success_File(JFrame parents) {
		super(parents, "Succès", true);
		this.setSize(400, 200);
		this.setLocationRelativeTo(parents);
		
		this.information = new JLabel("Votre fichier a été ouvert avec succès");
		this.ok = new JButton("OK");
		this.ok.addActionListener( e -> this.dispose());
		
		this.setLayout(new BorderLayout());
		this.add(this.information, BorderLayout.NORTH);
		this.add(this.ok, BorderLayout.SOUTH);
		this.setVisible(true);
	}
	
}
