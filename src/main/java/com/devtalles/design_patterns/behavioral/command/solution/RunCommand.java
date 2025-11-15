package com.devtalles.design_patterns.behavioral.command.solution;

/*
 * Esta es la acción que deseamos desacoplar.
 */
public class RunCommand implements Command {

	private Player player;

	public RunCommand(Player player) {
		this.player = player;
	}

	@Override
	public void execute() {
		player.run();
	}

	@Override
	public void undo() {
		System.out.println("Deje de correr!");
	}
}
