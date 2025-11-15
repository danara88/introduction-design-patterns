package com.devtalles.design_patterns.behavioral.command.problem;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Player player1 = new Player("Player 1");
		Scanner sc = new Scanner(System.in);

		System.out.println("DEMOSTRACIÓN DEL PROBLEMA");
		System.out.println("Comandos: A (Atacar), D (Defender), U (Usar ítem), R (Huir), Q (Salir)");

		while (true) {
			System.out.println("Ingresa un comando:");
			String input = sc.nextLine()
				.toUpperCase();

			if (input.equals("Q")) {
				break;
			}

			/*
			 * Problema:
			 * Estamos mesclando el manejo de entradas (input) con la
			 * lógica del manejo de cada una de las acciones (ataque, defensa, uso de ítem, huida).
			 *
			 * Si queremos agregar otra acción, tenemos que modificar esta estructura
			 * condicional, violando el principio de abierto/cerrado.
			 *
			 * Solución:
			 * Tenemos que desacomplar el input (manejo de entradas)  del ataque (lógica de ejecución).
			 */
			if (input.equals("A")) {
				player1.attack();
			} else if (input.equals("D")) {
				player1.defend();
			} else if (input.equals("U")) {
				player1.useItem();
			} else if (input.equals("R")) {
				player1.run();
			} else {
				System.out.println("Comando no reconocido.");
			}
			System.out.println("--------------------------------------");
		}
	}
}
