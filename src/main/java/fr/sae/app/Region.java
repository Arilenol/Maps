package fr.sae.app;




    public class Region {
        String nom_region;
        int latitude_max;
        int latitude_min;
        int longitude_max;
        int longitude_min;

        public Region(String nom, int lt_min, int lt_max, int lg_min, int lg_max) {
            nom_region = nom;
            latitude_max = lt_max;
            latitude_min = lt_min;
            longitude_max = lg_max;
            longitude_min = lg_min;
        }

        public String getNom_region() {
            return nom_region;
        }

        public int getLatitude_max() {
            return latitude_max;
        }

        public int getLatitude_min() {
            return latitude_min;
        }

        public int getLongitude_max() {
            return longitude_max;
        }

        public int getLongitude_min() {
            return longitude_min;
        }

            @Override
    public String toString() {
        return nom_region;
    }

    }

