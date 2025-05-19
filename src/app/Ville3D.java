package app;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

public class Ville3D {
	private static final MathContext MC = new MathContext(50, RoundingMode.FLOOR);
	private static final BigDecimal ONE_HUNDRED_EIGHTY = BigDecimal.valueOf(180);
	private static final BigDecimal SIXTY = BigDecimal.valueOf(60);
	private static final BigDecimal PI = new BigDecimal(Math.PI);
	private final double latitude;
	private final double longitude;
	
	public Ville3D(Ville2D v1) {
		//this.ville = v1;
		this.longitude = convertirVersDegreDecimal(v1.getX());
		this.latitude= convertirVersDegreDecimal(v1.getY());
		//this.longitude = convertirVersDegreDecimalBis(v1.getX());
		//this.latitude= convertirVersDegreDecimalBis(v1.getY());
	}
	
	public double convertirVersDegreDecimal(double nombre) {
	    double valeurAbsolue = Math.abs(nombre);        // Ignore le signe temporairement
	    int D = (int) valeurAbsolue;                    // Partie entière = degrés
	    double decimal = valeurAbsolue - D;             // Partie décimale
	    decimal = Math.round(decimal * 100.0) / 100.0;
	    
	    double M = decimal * 100;    					// Minutes
	    M = Math.round(M * 100.0) / 100.0;
	    double DD = D + M / 60.0;                       // Recalcul de degrés décimaux

	    
	    // Remettre le signe initial
	    if (nombre < 0) {
	        DD = -DD;
	    }
	    
	    double R = Math.PI * DD/180; 
	    
	    return R;
	}
	
	
	//Meme fonction qu'en haut mais en 12 fois plus précis
	
	public double convertirVersDegreDecimalBis(double nombre) {
		BigDecimal bd = BigDecimal.valueOf(nombre);
		BigDecimal dValue = BigDecimal.valueOf(bd.intValue()).abs();
		BigDecimal mValue = bd.remainder(BigDecimal.ONE).movePointRight(bd.scale()).abs();
		BigDecimal dd = mValue.divide(SIXTY).add(dValue);
		return dd.divide(ONE_HUNDRED_EIGHTY, MC).multiply(PI).doubleValue();
	}



	public double getLatitude() {
		return latitude;
	}

	public double getLongitude() {
		return longitude;
	}	

}
