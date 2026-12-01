package etat.naif;

import java.util.Scanner;

/**
 * Question 1 : solution sans pattern. L'état courant est un entier (constantes)
 * et appuyer() contient un gros switch. Pour changer le code, il faut réécrire
 * tout le switch (question 3).
 */
public class DigicodeNaif {

	private static final int ETAT_0 = 0;
	private static final int ETAT_1 = 1;
	private static final int ETAT_2 = 2;
	private static final int ETAT_3 = 3;
	private static final int NOT_OK = -1;

	private int etat = ETAT_0;

	public void appuyer(char c) {
		switch (etat) {
		case ETAT_0:
			etat = (c == 'a') ? ETAT_1 : NOT_OK;
			break;
		case ETAT_1:
			etat = (c == 'b') ? ETAT_2 : NOT_OK;
			break;
		case ETAT_2:
			if (c == 'c') {
				etat = ETAT_3;
				System.out.println("Porte ouverte !");
			} else {
				etat = NOT_OK;
			}
			break;
		default:
			break; // ETAT_3 et NOT_OK : on y reste
		}
	}

	private static Scanner sc;

	/** Programme de test fourni : lit des touches (a, b, c, d) jusqu'à une saisie invalide. */
	public static void main(String[] args) {
		DigicodeNaif d = new DigicodeNaif();
		sc = new Scanner(System.in);
		while (true) {
			String s = sc.next();
			if (s.length() == 1
					&& (s.charAt(0) == 'a' || s.charAt(0) == 'b' || s.charAt(0) == 'c' || s.charAt(0) == 'd'))
				d.appuyer(s.charAt(0));
			else
				break;
		}
	}
}
