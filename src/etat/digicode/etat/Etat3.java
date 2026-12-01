package etat.digicode.etat;

import etat.digicode.Digicode;

/** État 3 : "a b c" reconnu, code correct (état final, les touches suivantes sont ignorées). */
public class Etat3 implements Etat {
	@Override
	public void appuyer(Digicode d, char c) {
		// état final : rien à faire
	}
}
