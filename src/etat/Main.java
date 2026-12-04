package etat;

import etat.digicode.Digicode;
import etat.naif.DigicodeNaif;

public class Main {

	private static void tester(String code) {
		System.out.println("Séquence \"" + code + "\" :");
		Digicode d = new Digicode();
		for (char c : code.toCharArray()) {
			d.push(c);
		}
	}

	public static void main(String[] args) {
		System.out.println("=== Corrigé TD7 : digicode avec le pattern État ===");
		tester("abc");  // porte ouverte
		tester("abd");  // rien : état notOK
		tester("aabc"); // rien : le 2e 'a' est une erreur

		System.out.println("\n=== Version naïve (question 1) ===");
		DigicodeNaif n = new DigicodeNaif();
		for (char c : "abc".toCharArray()) {
			n.appuyer(c);
		}
	}
}
