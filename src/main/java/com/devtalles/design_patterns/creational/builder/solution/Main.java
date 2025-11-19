package com.devtalles.design_patterns.creational.builder.solution;

public class Main {

	public static void main(String[] args) {
		GameCharacter mage = new GameCharacter.Builder().withName("Gandalf")
			.withType("Mage")
			.build();

		mage.showStats();
	}
}
