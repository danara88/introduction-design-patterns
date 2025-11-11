package com.devtalles.design_patterns.behavioral.observer.solution;

public class Main {

	public static void main(String[] args) {
		Player player = new Player();

		player.addObserver(new HealthBar());
		player.addObserver(new GameLogger());
		player.addObserver(new AhievementTracker());

		player.takeDamage(10);
		System.out.println("===========================");
		player.takeDamage(40);
	}
}
