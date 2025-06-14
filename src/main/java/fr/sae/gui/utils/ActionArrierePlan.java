package fr.sae.gui.utils;

public interface ActionArrierePlan<T> {
	
	
	void preAction();
	
	T actionEnArrierePlan();
	
	void retourAction(T res);
	
}
