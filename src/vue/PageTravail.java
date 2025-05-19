package vue;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class PageTravail extends JFrame {

	private JLabel information;
	private JButton ok;
	
	public PageTravail() {
		this.setTitle("Page de Travail");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLayout(new BorderLayout());

	
		this.initComposant();
		this.setMinimumSize(new Dimension(700, 550));
		this.setLocationRelativeTo(null);
		this.setVisible(true);
		this.setSize(400, 200);
		this.setLocationRelativeTo(null);
	}

	private void initComposant() {
		this.information = new JLabel("Votre fichier a été ouvert avec succès");
		this.ok = new JButton("OK");
		this.ok.addActionListener( e -> this.dispose());
		
		this.setLayout(new BorderLayout());
		this.add(this.information, BorderLayout.NORTH);
		this.add(this.ok, BorderLayout.SOUTH);
		
	}
}
