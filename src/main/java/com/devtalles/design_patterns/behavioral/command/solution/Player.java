package com.devtalles.design_patterns.behavioral.command.solution;

public class Player {

	private String name;

	public Player(String name) {
		this.name = name;
		System.out.println("Player " + name + " created.");
	}

	public void attack() {
		System.out.println(name + " is attacking!");
	}

	public void defend() {
		System.out.println(name + " is defending!");
	}

	public void useItem() {
		System.out.println(name + " is using an item!");
	}

	public void run() {
		System.out.println(name + " is running away! 🏃🏻");
	}
}
