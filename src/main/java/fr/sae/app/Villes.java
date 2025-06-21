package fr.sae.app;

import java.util.Collections;
import java.util.List;

public class Villes {
	private final List<Ville> listVilles;
	
	public Villes(List<Ville> listVille) {
		this.listVilles = listVille;
	}
	
	public Villes() {
		this.listVilles = Collections.emptyList();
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
}
