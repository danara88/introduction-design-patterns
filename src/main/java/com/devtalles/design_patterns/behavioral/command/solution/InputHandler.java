package com.devtalles.design_patterns.behavioral.command.solution;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/*
 * Encargado de asocial las keys con los commands
 */
public class InputHandler {

	private Map<String, Command> commands = new HashMap<>();
	private Stack<Command> history = new Stack<>();

	public void bind(String key, Command command) {
		commands.put(key, command);
	}

	public void handeInput(String key) {
		Command command = commands.get(key);
		if (command != null) {
			command.execute();
			history.push(command);
		} else {
			System.out.println("No command bound to key: " + key);
		}
	}

	public void undoLastCommand() {
		if (! history.isEmpty()) {
			Command lastCommand = history.pop();
			System.out.println("Deshaciendo el último comando...");
			lastCommand.undo();
		} else {
			System.out.println("No hay comandos para deshacer.");
		}
	}
}
