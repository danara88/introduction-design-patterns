package com.devtalles.design_patterns.behavioral.observer.solution;

import java.util.ArrayList;
import java.util.List;

public class Player implements Subject {

	private int health;

	/*
	 * Esta es una lista de todos los observadores que estan suscritos a este sujeto.
	 */
	private List<Observer> observers = new ArrayList<>();

	public void takeDamage(int damage) {
		this.health -= damage;
		System.out.println("Player took " + damage + " damage, current health: " + this.health);
		notifyObservers();
	}

	@Override
	public void addObserver(Observer observer) {
		observers.add(observer);
	}

	@Override
	public void removeObserver(Observer observer) {
		observers.remove(observer);
	}

	@Override
	public void notifyObservers() {
		for (Observer observer : observers) {
			observer.update(health);
		}
	}
}
