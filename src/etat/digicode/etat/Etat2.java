package etat.digicode.etat;

import etat.digicode.Digicode;

/** État 2 : "a b" reconnu. */
public class Etat2 implements Etat {
	@Override
	public void appuyer(Digicode d, char c) {
		if (c == 'c') {
			d.setEtat(new Etat3());
			d.ouvrirPorte();
		} else {
			d.setEtat(new EtatNotOK());
		}
	}
}
