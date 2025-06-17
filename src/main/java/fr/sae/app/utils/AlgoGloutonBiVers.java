package fr.sae.app.utils;

import fr.sae.app.TableauVilles;
import fr.sae.app.Villes;

public class AlgoGloutonBiVers {

    private Villes listeLieuxTries;
    private TableauVilles parametre;

    public AlgoGloutonBiVers(TableauVilles parametre) {
        this.parametre = parametre;

        if(parametre.getTableauVille2D() != null){
            listeLieuxTries= (Villes) AlgoGloutonVersEuc.FctAlgoGlouton(parametre.getTableauVille2D())[0];
        }

        if(parametre.getTableauVille3D()!=null){
            listeLieuxTries= (Villes) AlgoGloutonVersGeo.FctAlgoGlouton(parametre.getTableauVille3D())[0];

        }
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

    

    


}
