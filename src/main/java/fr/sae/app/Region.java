package fr.sae.app;




    public class Region {
        String nomRegion;
        int latitudeMax;
        int latitudeMin;
        int longitudeMax;
        int longitudeMin;

        public Region(String nom, int ltMin, int ltMax, int lgMin, int lgMax) {
            nomRegion = nom;
            latitudeMax = ltMax;
            latitudeMin = ltMin;
            longitudeMax = lgMax;
            longitudeMin = lgMin;
        }

        public String getnomRegion() {
            return nomRegion;
        }

        public int getlatitudeMax() {
            return latitudeMax;
        }

        public int getlatitudeMin() {
            return latitudeMin;
        }

        public int getlongitudeMax() {
            return longitudeMax;
        }

        public int getlongitudeMin() {
            return longitudeMin;
        }

            @Override
    public String toString() {
        return nomRegion;
    }

    }

