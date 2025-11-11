package com.devtalles.design_patterns.creational.singleton.problem;

public class Player {

	private int id;

	public Player(IDGenerator idGenerator) {
		this.id = idGenerator.generateId();
	}

	public void showId() {
		System.out.println("Player ID: " + id);
	}
}
