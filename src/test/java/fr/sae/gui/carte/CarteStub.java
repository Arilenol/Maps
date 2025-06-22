package fr.sae.gui.carte;

import fr.sae.app.TableauVilles;

public class CarteStub extends Carte {

	public CarteStub(TableauVilles tv) {
		super(tv);
	}
	
	@Override
	protected boolean testFile() {
		return false;
	}

}
