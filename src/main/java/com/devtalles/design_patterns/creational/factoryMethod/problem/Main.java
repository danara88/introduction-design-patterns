package com.devtalles.design_patterns.creational.factoryMethod.problem;

public class Main {

	public static void main(String[] args) {
		/*
		 * El cliente esta creando instancias de clases concretas.
		 */
		Enemy goblin = new Enemy("Goblin");
		Enemy troll = new Enemy("Troll");

		/*
		 * Problema:
		 * Queremos crear distintos tipos de enemigos (Goblin, Troll, Dragon, etc.)
		 * Estamos instanciando objetos directamente utilizando "new".
		 * Esto ocaciona que el código conozca demasiado sobre las clases concretas.
		 * Si queremos cambiar la forma de creación, agregando configuraciones u otro atributo,
		 * tenemos que modificar el códigfo del cliente, rompiendo el principio de abierto/cerrado de SOLID.
		 *
		 * Solucion:
		 * Crear una Factory Method que se encargue de la creación de los objetos.
		 */
		goblin.attack();
		troll.attack();
	}
}
