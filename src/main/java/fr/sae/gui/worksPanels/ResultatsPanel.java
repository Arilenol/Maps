package fr.sae.gui.worksPanels;

import java.awt.BorderLayout;
import java.awt.Color;
import java.util.List;

import javax.swing.JPanel;
import fr.sae.app.TableauVilles;
import fr.sae.app.Ville;
import fr.sae.app.Villes;
import fr.sae.app.utils.AlgoInsert;
import fr.sae.gui.utils.AbstractActionArrierePlan;
import fr.sae.gui.utils.ActionArrierePlan;
import fr.sae.gui.utils.ExecutionActionArrierePlan;

@SuppressWarnings("serial")
public class ResultatsPanel extends JPanel {

	private TableauVilles tab;
	private ExecutionActionArrierePlan execAlgo = new ExecutionActionArrierePlan();
	
	public ResultatsPanel(TableauVilles tab) {
		this.tab = tab;
		this.setVisible(true);
		this.initComposants();
	}

	private void initComposants() {
		// Création des résultats

		this.execAlgo.execution(actionAlgo);

		// Organisation du panel
		this.setLayout(new BorderLayout());
		this.setBackground(Color.LIGHT_GRAY);

	}


	private ActionArrierePlan<Villes> actionAlgo = new AbstractActionArrierePlan<>() {
		@Override
		public Villes actionEnArrierePlan() {
			AlgoInsert result = new AlgoInsert(tab);
			return result.getCircuit();
		}

		@Override
		public void retourAction(Villes villes) {
			notifierVilles(villes.getVilles());
		}
	};
	
	private void notifierVilles(List<Ville> listVilles) {
		listVilles.forEach(ville -> System.out.println(ville));

	}
}
