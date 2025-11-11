package com.devtalles.design_patterns.creational.singleton.problem;

public class Main {

	public static void main(String[] args) {
		IDGenerator gen1 = new IDGenerator();
		IDGenerator gen2 = new IDGenerator();

		Player player = new Player(gen1); // ID 1
		Enemy enemy = new Enemy(gen2); // ID 1 -> ID repetoido

		player.showId();
		enemy.showId();
	}
}
