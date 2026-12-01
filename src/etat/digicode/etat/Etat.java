package etat.digicode.etat;

import etat.digicode.Digicode;

/** Interface État : une seule méthode, le comportement dépend de l'état courant. */
public interface Etat {
	void appuyer(Digicode d, char c);
}
