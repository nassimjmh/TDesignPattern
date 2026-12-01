package etat.digicode.etat;

import etat.digicode.Digicode;

/** État notOK : au moins un caractère erroné, on y reste quelle que soit la touche. */
public class EtatNotOK implements Etat {
	@Override
	public void appuyer(Digicode d, char c) {
		// reste dans notOK
	}
}
