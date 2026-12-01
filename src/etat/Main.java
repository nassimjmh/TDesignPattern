package etat;

import etat.digicode.Digicode;
import etat.naif.DigicodeNaif;

public class Main {

	private static void tester(String code) {
		System.out.print("Séquence \"" + code + "\" (avec le pattern État) : ");
		Digicode d = new Digicode();
		for (char c : code.toCharArray()) {
			d.appuyer(c);
		}
		System.out.println("état final = " + d.getEtat().getClass().getSimpleName());
	}

	public static void main(String[] args) {
		System.out.println("=== Digicode : version avec le pattern État ===");
		tester("abc");   // porte ouverte
		tester("abd");   // notOK
		tester("aabc");  // notOK : le 2e 'a' est une erreur
		tester("bc");    // notOK dès le premier caractère

		System.out.println("\n=== Digicode : version naïve (question 1) ===");
		DigicodeNaif n = new DigicodeNaif();
		for (char c : "abc".toCharArray()) {
			n.appuyer(c);
		}
	}
}
