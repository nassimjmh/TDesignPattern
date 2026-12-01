package etat.digicode.etat;

import etat.digicode.Digicode;

/** État 1 : "a" reconnu. */
public class Etat1 implements Etat {
	@Override
	public void appuyer(Digicode d, char c) {
		d.setEtat(c == 'b' ? new Etat2() : new EtatNotOK());
	}
}
