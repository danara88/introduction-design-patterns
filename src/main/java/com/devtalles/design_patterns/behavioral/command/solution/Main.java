package com.devtalles.design_patterns.behavioral.command.solution;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Player player = new Player("Daniel");

		/*
		 * Crear los comportamientos.
		 */
		Command attackCommand = new AttackCommand(player);
		Command defendCommand = new DefendCommand(player);
		Command runCommand = new RunCommand(player);

		InputHandler inputHandler = new InputHandler();

		/*
		 * Asignar los comandos a las teclas.
		 */
		inputHandler.bind("A", attackCommand);
		inputHandler.bind("D", defendCommand);
		inputHandler.bind("R", runCommand);

		Scanner sc = new Scanner(System.in);

		System.out.println("DEMOSTRACIÓN DE LA SOLUCION CON EL PATRÓN COMMAND");
		System.out.println("Comandos: A (Atacar), D (Defender), R (Corer), Q (Salir)");
		System.out.println("Escribe 'U' para deshacer el último comando.");

		while (true) {
			System.out.println("Ingresa un comando:");
			String input = sc.nextLine()
				.toUpperCase();

			if (input.equals("Q")) {
				break;
			}

			if (input.equals("U")) {
				inputHandler.undoLastCommand();
			} else {
				inputHandler.handeInput(input);
			}
			System.out.println("--------------------------------------");
		}
		
		sc.close();
		System.out.println("Juego terminado.");
	}
}
