package fr.sae.app;

public class GeoUtils {

	// Rayon de la Terre
	private static final double EARTH_RADIUS_KM = 6378.0;

	/**
	 * Convertit une valeur exprimée en degrés et minutes (format décimal, ex.
	 * 48.30) en radians.
	 *
	 * @param degresEtMinutes la valeur en degrés et minutes (ex. 48.30 pour 48°30')
	 * @return l'angle en radians
	 */
	private static double convertirVersDegreDecimal(double nombre) {
		double valeurAbsolue = Math.abs(nombre); // Ignore le signe temporairement
		int D = (int) valeurAbsolue; // Partie entière = degrés
		double decimal = valeurAbsolue - D; // Partie décimale
		decimal = Math.round(decimal * 100.0) / 100.0;

		double M = decimal * 100; // Minutes
		M = Math.round(M * 100.0) / 100.0;
		double DD = D + M / 60.0; // Recalcul de degrés décimaux

		// Remettre le signe initial
		if (nombre < 0) {
			DD = -DD;
		}

		double R = Math.PI * DD / 180;

		return R;
	}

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
	public static int convertirVers3D(Ville3D v1, Ville3D v2) {

		double phiA = convertirVersDegreDecimal(v1.getLongitude());
		double phiB = convertirVersDegreDecimal(v2.getLongitude());
		double lambdaA = convertirVersDegreDecimal(v1.getLatitude());
		double lambdaB = convertirVersDegreDecimal(v2.getLatitude());

		double angle = Math
				.acos(Math.sin(lambdaA) * Math.sin(lambdaB) + Math.cos(lambdaA) * Math.cos(lambdaB) * Math.cos(phiA - phiB));

		return (int) (EARTH_RADIUS_KM * angle);

	}
//	
//	public static double convertirVers3DBis(Ville3D v1, Ville3D v2) {
//
//		double phiA = convertirVersDegreDecimal(v1.getLongitude());
//		double phiB = convertirVersDegreDecimal(v2.getLongitude());
//		double lambdaA = convertirVersDegreDecimal(v1.getLatitude());
//		double lambdaB = convertirVersDegreDecimal(v2.getLatitude());
//
//		
//		BigDecimal sinPhiAxSinPhiB = BigDecimal.valueOf(Math.sin(phiA)).multiply(BigDecimal.valueOf(Math.sin(phiB)));
//		BigDecimal cosPhiAxCosPhiB = BigDecimal.valueOf(Math.cos(phiA)).multiply(BigDecimal.valueOf(Math.cos(phiB)));
//		BigDecimal lambdaALambdaB = BigDecimal.valueOf(lambdaA).subtract(BigDecimal.valueOf(lambdaB), MC);
//		BigDecimal cosLambdaALambdaB = BigDecimal.valueOf(Math.cos(lambdaALambdaB.doubleValue()));
//		
//		double angle = Math.acos(cosPhiAxCosPhiB.multiply(cosLambdaALambdaB, MC).add(sinPhiAxSinPhiB, MC).doubleValue());
//		
//		return EARTH_RADIUS_KM * angle;
//
//	}
//
//	private static final MathContext MC = new MathContext(50, RoundingMode.FLOOR);
//	private static final BigDecimal ONE_HUNDRED_EIGHTY = BigDecimal.valueOf(180);
//	private static final BigDecimal SIXTY = BigDecimal.valueOf(60);
//	private static final BigDecimal PI = new BigDecimal(Math.PI);	
//	
//	public static double convertirVersDegreDecimalBis(double nombre) {
//		BigDecimal bd = BigDecimal.valueOf(nombre);
//		BigDecimal dValue = BigDecimal.valueOf(bd.intValue()).abs();
//		BigDecimal mValue = bd.remainder(BigDecimal.ONE).movePointRight(bd.scale()).abs();
//		BigDecimal dd = mValue.divide(SIXTY,MC).add(dValue);
//		return dd.divide(ONE_HUNDRED_EIGHTY, MC).multiply(PI).doubleValue();
//	}

}
