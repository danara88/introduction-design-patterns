package com.devtalles.design_patterns.behavioral.observer.solution;

public class HealthBar implements Observer {

	@Override
	public void update(int health) {
		System.out.println("♥️ Health bar updated to: " + health);
	}
}
