package com.devtalles.design_patterns.creational.singleton.solution;

public class Player {

	private final int id;

	public Player() {
		this.id = IDGenerator.getInstance()
			.generateId();
	}

	public void showId() {
		System.out.println("Player ID: " + id);
	}
}
