package strategie;

import strategie.shifumi.Attack;
import strategie.shifumi.Player;
import strategie.strategy.RandomStrategy;
import strategie.strategy.SameAttackStrategy;

/** Démonstration sans saisie ; pour jouer au clavier : strategie.shifumi.Player. */
public class Main {

	public static void main(String[] args) {
		Player p1 = new Player("Aléatoire", new RandomStrategy());
		Player p2 = new Player("Toujours pierre", new SameAttackStrategy(Attack.PIERRE));
		for (int i = 0; i < 5; i++) {
			Attack a1 = p1.play();
			Attack a2 = p2.play();
			System.out.println(p1.getName() + " fait " + a1 + ", " + p2.getName() + " fait " + a2);
			if (a1.compare(a2) > 0) {
				p1.addPoints(1);
			} else if (a1.compare(a2) < 0) {
				p2.addPoints(1);
			}
		}
		System.out.println(">>> SCORES <<<");
		System.out.println(p1);
		System.out.println(p2);
	}
}
