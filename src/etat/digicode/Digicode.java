package etat.digicode;

import java.util.Scanner;

import etat.digicode.etat.Etat;
import etat.digicode.etat.Etat0;

/**
 * Contexte du pattern État : le digicode délègue chaque touche à son état courant.
 * Code à vérifier : "a b c".
 */
public class Digicode {

	private Etat etat = new Etat0();

	/** Appelé par les états pour changer l'état courant (transition). */
	public void setEtat(Etat etat) {
		this.etat = etat;
	}

	public Etat getEtat() {
		return etat;
	}

	public void appuyer(char c) {
		etat.appuyer(this, c);
	}

	/** Action déclenchée à l'entrée dans l'état 3. */
	public void ouvrirPorte() {
		System.out.println("Porte ouverte !");
	}

	private static Scanner sc;

	/** Programme de test fourni : lit des touches (a, b, c, d) jusqu'à une saisie invalide. */
	public static void main(String[] args) {
		Digicode d = new Digicode();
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
