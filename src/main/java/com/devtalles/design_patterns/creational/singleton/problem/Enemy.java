package com.devtalles.design_patterns.creational.singleton.problem;

public class Enemy {

	private int id;

	public Enemy(IDGenerator idGenerator) {
		this.id = idGenerator.generateId();
	}

	public void showId() {
		System.out.println("Enemy ID: " + id);
	}
}
