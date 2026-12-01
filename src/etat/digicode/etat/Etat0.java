package etat.digicode.etat;

import etat.digicode.Digicode;

/** État 0 : aucun caractère reconnu. */
public class Etat0 implements Etat {
	@Override
	public void appuyer(Digicode d, char c) {
		d.setEtat(c == 'a' ? new Etat1() : new EtatNotOK());
	}
}
