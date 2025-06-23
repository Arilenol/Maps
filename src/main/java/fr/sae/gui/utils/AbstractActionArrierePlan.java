package fr.sae.gui.utils;

/**
 * Implémentation abstraite de l'interface {@link ActionArrierePlan},
 * fournissant des implémentations vides pour les méthodes {@code preAction()}
 * et {@code retourAction(T)}.
 * <p>
 * Cette classe est destinée à être étendue. Elle permet de ne redéfinir que les
 * méthodes utiles sans imposer d'implémentation à toutes les méthodes de
 * l'interface.
 *
 * @param <T> le type du résultat retourné par l'action en arrière-plan
 */
public abstract class AbstractActionArrierePlan<T> implements ActionArrierePlan<T> {

	@Override
	public void preAction() {
	}

	@Override
	public void retourAction(T res) {
	}

}
