package fr.sae.app;

public abstract class AbstractVille implements Ville {
	private Integer id;
	
	public AbstractVille(Integer id) {
		this.id = id;
	}

	@Override
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "Ville ID =" + id ;
	}
	
	
	
}
