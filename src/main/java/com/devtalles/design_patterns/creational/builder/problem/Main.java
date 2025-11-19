package com.devtalles.design_patterns.creational.builder.problem;

public class Main {

	public static void main(String[] args) {
		/*
		 * Tenemos muchos parámetros en el constructor, lo que dificulta la creación de
		 * objetos y la legibilidad del código.
		 *
		 * Si deseo agregar otra propiedad, debo modificar el constructor y todas las instancias
		 * existentes.
		 *
		 * Además, algunas propiedades pueden ser opcionales, pero el constructor no refleja eso.
		 */
		GameCharacter character = new GameCharacter("Archer", "Elf", 5, 15, 10, 5, 20, 25, 1000);

		character.showStats();
	}
}
