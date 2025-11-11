package com.devtalles.design_patterns.creational.singleton.solution;

public class Enemy {

	private final int id;

	public Enemy() {
		this.id = IDGenerator.getInstance()
			.generateId();
	}

	public void showId() {
		System.out.println("Enemy ID: " + id);
	}
}
