package com.devtalles.design_patterns.behavioral.observer.solution;

/*
 * Este se comporta como el observable.
 * Este representa el flujo de los datos.
 */
public interface Subject {

	void addObserver(Observer observer);

	void removeObserver(Observer observer);

	void notifyObservers();
}
