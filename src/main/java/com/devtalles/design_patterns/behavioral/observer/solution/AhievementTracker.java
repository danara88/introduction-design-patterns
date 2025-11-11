package com.devtalles.design_patterns.behavioral.observer.solution;

public class AhievementTracker implements Observer {

	@Override
	public void update(int health) {
		if (health < 50) {
			System.out.println("🏅Achievement unlocked: Survivor!");
		}
	}
}
