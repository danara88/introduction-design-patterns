package com.devtalles.design_patterns.creational.singleton.solution;

public class Main {

	public static void main(String[] args) {
		Player player1 = new Player(); // ID 1
		Enemy enemy1 = new Enemy();
		Player player2 = new Player();// ID 2

		player1.showId();
		enemy1.showId();
		player2.showId();
	}
}
