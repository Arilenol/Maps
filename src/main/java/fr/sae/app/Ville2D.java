package fr.sae.app;

public class Ville2D extends AbstractVille {
	Integer id;
	private double x;
	private double y;

	public Ville2D(Integer id, double x, double y) {
		super(id);
		this.x = x;
		this.y = y;
	}

	public void setid(Integer name) {
		this.id = name;
	}

	public double getX() {
		return x;
	}

	public void setX(double x) {
		this.x = x;
	}

	public double getY() {
		return y;
	}

	public void setY(double y) {
		this.y = y;
	}

	@Override
	public String toString() {
		return super.toString() + " latitude = " + x + ", longitude = " + y;
	}

@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    Ville2D autre = (Ville2D) obj;
    
    // sécurisation : ne pas appeler .equals() sur null
    if (this.getId() == null || autre.getId() == null) return false;

    return this.getId().equals(autre.getId()) &&
           Double.compare(x, autre.x) == 0 &&
           Double.compare(y, autre.y) == 0;
}


	@Override
	public int hashCode() {
		return java.util.Objects.hash(id, x, y);
	}

}