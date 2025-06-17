package fr.sae.app.utils;

import fr.sae.app.TableauVilles;
import fr.sae.app.Villes;

public class AlgoPCCVRBiVers {

    private Villes listeLieuxTries;
    private TableauVilles parametre;
    private long tempsExecution;

    public AlgoPCCVRBiVers(TableauVilles parametre) {
        this.parametre = parametre;
        Object[] tab = new Object[3];

        if(parametre.getTableauVille2D() != null){
            tab=AlgoPCCVRVersEuc.fonction_plus_court_chemin_glouton(parametre.getTableauVille2D());
            listeLieuxTries= (Villes) tab[0];
        }

        if(parametre.getTableauVille3D()!=null){
            tab= AlgoPCCVRVersGeo.fonction_plus_court_chemin_glouton(parametre.getTableauVille3D());
            listeLieuxTries= (Villes) tab[0];
        }
        tempsExecution=(long) tab[2];


    }

    public Villes getListeLieuxTries() {
        return listeLieuxTries;
    }

    public void setListeLieuxTries(Villes listeLieuxTries) {
        this.listeLieuxTries = listeLieuxTries;
    }

    public TableauVilles getParametre() {
        return parametre;
    }

    public void setParametre(TableauVilles parametre) {
        this.parametre = parametre;
    }

    public long getTempsExecution() {
        return tempsExecution;
    }

    

    


}
