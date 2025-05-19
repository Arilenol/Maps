package app;

public class Algo {
	private static final double EARTH_RADIUS_KM = 6378.0; // Rayon de la Terre

	/**
	 * Calcule la distance en kilomètres entre deux villes en utilisant la formule
	 * de la distance orthodromique (grande cercle) sur une sphère.
	 * <p>
	 * Les coordonnées (latitude et longitude) doivent être en radians.
	 *
	 * @author Leny
	 * @param v1 La première ville (avec latitude et longitude en radians)
	 * @param v2 La deuxième ville (avec latitude et longitude en radians)
	 * @return La distance entre les deux villes en kilomètres
	 */
	public static double convertirVers3D(Ville3D v1, Ville3D v2) {

		double phiA = v1.getLongitude();
		double phiB = v2.getLongitude();
		double lambdaA = v1.getLatitude();
		double lambdaB = v2.getLatitude();

		double angle = Math
				.acos(Math.sin(phiA) * Math.sin(phiB) + Math.cos(phiA) * Math.cos(phiB) * Math.cos(lambdaA - lambdaB));

		return EARTH_RADIUS_KM * angle;

	}

}
