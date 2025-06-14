package fr.sae.app;

import java.util.Collections;
import java.util.List;

public class Villes {
	private final List<Ville> villes;
	
	public Villes(List<Ville> listVille) {
		this.villes = listVille;
	}
	
	public Villes() {
		this.villes = Collections.emptyList();
	}

	public List<Ville> getVilles() {
		return villes;
	}

	public int size() {
		return this.villes.size();
	}

	public boolean isEmpty() {
		return this.villes.isEmpty();
	}
}
