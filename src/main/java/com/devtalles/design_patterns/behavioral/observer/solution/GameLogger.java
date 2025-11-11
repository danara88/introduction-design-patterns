package com.devtalles.design_patterns.behavioral.observer.solution;

public class GameLogger implements Observer {

	@Override
	public void update(int health) {
		System.out.println("Player health: " + health);
	}
}
