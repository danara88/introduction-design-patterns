package com.devtalles.design_patterns.behavioral.command.solution;

/*
 * Esta es la acción que deseamos desacoplar.
 */
public class AttackCommand implements Command {

	private Player player;

	public AttackCommand(Player player) {
		this.player = player;
	}

	@Override
	public void execute() {
		player.attack();
	}

	@Override
	public void undo() {
		System.out.println("Deje de atacar!");
	}
}
