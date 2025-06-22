package fr.sae.gui.utils;

import java.awt.EventQueue;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutionActionArrierePlan {

	private ExecutorService executeur = Executors.newSingleThreadExecutor();
	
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
