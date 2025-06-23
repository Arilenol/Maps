package fr.sae.app;

import java.util.ArrayList;
import java.util.List;

public class Villes {
	private final List<Ville> listVilles;
	
    public Villes(List<Ville> listVille) {
        this.listVilles = new ArrayList<>(listVille);
    }

    public Villes() {
        this.listVilles = new ArrayList<>();
    }

	public List<Ville> getVilles() {
		return listVilles;
	}

	public int size() {
		return this.listVilles.size();
	}

	public boolean isEmpty() {
		return this.listVilles.isEmpty();
	}
	
    public void ajouterVille(Ville ville) {
        this.listVilles.add(ville);
    }

	public void addAll(TableauVilles parametre){
		this.listVilles.addAll(parametre.getTableauVille());
	}

	public Ville get(int i){
		return this.listVilles.get(i); 
	}
}
