package fr.sae.gui.utils;

import java.awt.EventQueue;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Permet d'exécuter une action en arrière-plan tout en respectant le modèle de
 * thread de Swing.
 * <p>
 * Cette classe utilise un {@link ExecutorService} à un seul thread pour
 * exécuter la tâche de fond et assure que le résultat est traité sur le thread
 * de l'interface graphique (EDT).
 */
public class ExecutionActionArrierePlan {

	private ExecutorService executeur = Executors.newSingleThreadExecutor();

	/**
	 * Lance une action en arrière-plan en respectant les phases suivantes :
	 * <ul>
	 * <li>{@link ActionArrierePlan#preAction()} est exécutée immédiatement sur
	 * l'EDT.</li>
	 * <li>{@link ActionArrierePlan#actionEnArrierePlan()} est exécutée sur un
	 * thread séparé.</li>
	 * <li>{@link ActionArrierePlan#retourAction(Object)} est appelée ensuite sur
	 * l'EDT avec le résultat.</li>
	 * </ul>
	 *
	 * @param action l'action à exécuter
	 * @param <T>    le type du résultat produit par l'action
	 * @return un {@link Future} représentant le traitement en arrière-plan
	 */
	public <T> Future<T> execution(ActionArrierePlan<T> action) {
		action.preAction();
		Callable<T> tache = new Callable<T>() {
			@Override
			public T call() throws Exception {
				try {
					T res = action.actionEnArrierePlan();
					invokeAndWait(() -> action.retourAction(res));
				} catch (RuntimeException e) {
					EventQueue.invokeLater(() -> {
						throw e;
					});
				}
				return null;
			}
			/**
			 * Exécute une action sur l'EDT et attend sa fin.
			 *
			 * @param r tâche à exécuter
			 */
			private void invokeAndWait(Runnable r) {
				try {
					EventQueue.invokeAndWait(r);
				} catch (InvocationTargetException | InterruptedException e) {
					throw new IllegalArgumentException(e);
				}
			}
		};
		return executeur.submit(tache);
	}

}
