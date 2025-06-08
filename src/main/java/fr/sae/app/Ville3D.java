package fr.sae.app;

public class Ville3D extends AbstractVille {
	private final double latitude;
	private final double longitude;
	
	public Ville3D(Integer id, double latitude, double longitude) {
		super(id);
		this.longitude = longitude;
		this.latitude= latitude;
	}
	
	public double getLatitude() {
		return latitude;
	}

	public double getLongitude() {
		return longitude;
	}

	@Override
	public String toString() {
		return super.toString() + " latitude = " + latitude + ", longitude = " + longitude ;
	}	
	
	

}
