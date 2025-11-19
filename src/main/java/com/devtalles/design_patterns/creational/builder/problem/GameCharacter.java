package com.devtalles.design_patterns.creational.builder.problem;

public class GameCharacter {

	private String name;
	private String type;
	private int level;
	private int strength;
	private int defense;
	private int magic;
	private int speed;
	private int agility;
	private int experience;

	/*
	 * Problema: Tenemos muchos parámetros en el constructor, lo que dificulta la creación de
	 * objetos y la legibilidad del código.
	 */
	public GameCharacter(String name, String type, int level, int strength, int defense, int magic, int speed,
		int agility, int experience) {
		this.name = name;
		this.type = type;
		this.level = level;
		this.strength = strength;
		this.defense = defense;
		this.magic = magic;
		this.speed = speed;
		this.agility = agility;
		this.experience = experience;
	}

	public void showStats() {
		System.out.println("Name: " + name);
		System.out.println("Type: " + type);
		System.out.println("Level: " + level);
		System.out.println("Strength: " + strength);
		System.out.println("Defense: " + defense);
		System.out.println("Magic: " + magic);
		System.out.println("Speed: " + speed);
		System.out.println("Agility: " + agility);
		System.out.println("Experience: " + experience);
	}
}
