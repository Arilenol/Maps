package fr.sae.gui.utils;

/**
 * Interface représentant une action pouvant être exécutée en arrière-plan.
 * <p>
 * Elle permet de définir trois étapes :
 * <ul>
 * <li>{@code preAction()} : exécutée sur le thread principal avant de lancer
 * l'action.</li>
 * <li>{@code actionEnArrierePlan()} : exécutée en tâche de fond, sur un thread
 * séparé.</li>
 * <li>{@code retourAction(T res)} : appelée une fois l'action terminée, avec le
 * résultat, sur le thread principal.</li>
 * </ul>
 *
 * @param <T> le type du résultat produit par l’action en arrière-plan
 */
public interface ActionArrierePlan<T> {

	/**
	 * Action préparatoire exécutée sur le thread principal avant le traitement en
	 * arrière-plan.
	 * <p>
	 * Cette méthode peut servir, par exemple, à désactiver des composants de
	 * l’interface ou à afficher un indicateur de chargement comme un sablier.
	 */
	void preAction();

	/**
	 * L’action principale à effectuer en arrière-plan.
	 * <p>
	 * Cette méthode est appelée sur un thread séparé pour éviter de bloquer
	 * l’interface utilisateur.
	 *
	 * @return le résultat de l’action
	 */
	T actionEnArrierePlan();

	/**
	 * Méthode appelée une fois l’action terminée, avec le résultat retourné.
	 * <p>
	 * Cette méthode est exécutée sur le thread principal, et peut donc mettre à
	 * jour l’interface utilisateur.
	 *
	 * @param res le résultat de l’action effectuée en arrière-plan
	 */
	void retourAction(T res);

}
