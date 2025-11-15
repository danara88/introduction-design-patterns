package com.devtalles.design_patterns.behavioral.command.solution;

/*
 * Esta es la acción que deseamos desacoplar.
 */
public class DefendCommand implements Command {

	private Player player;

	public DefendCommand(Player player) {
		this.player = player;
	}

	@Override
	public void execute() {
		player.defend();
	}

	@Override
	public void undo() {
		System.out.println("Deje de defender!");
	}
}
