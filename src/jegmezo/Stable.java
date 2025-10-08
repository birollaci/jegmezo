package jegmezo;

/**
 * A stabil j�gt�bl�t megval�s�t� oszt�ly.
 */
public class Stable extends Tile {

	/**
	 * A h�vihar k�vetkezm�nyeit v�grehajht� met�dus.
	 * N�veli a h�r�teget 1-el, ha a t�bl�n �p�tm�ny �ll akkor az �l�l�nyek nem szenvednek a h�vihart�l,
	 * viszont ha nincs akkor igen.
	 * 
	 * @return a h�vhar sikeress�ge
	 */
	public boolean hitByBlizzard() {
		increaseSnow(1);
		if(building == null) {
			for(LivingThings lt : livingThingsOnTile) {
				lt.hitByBlizzard();
			}
		}
		else {
			if(!building.hitByBlizzard()) {
				for(LivingThings lt : livingThingsOnTile) {
					lt.hitByBlizzard();
				}
			}
		}
		return true;
		
	}

	/**
	 * A t�bla �l�l�nyeihez rakja a kapott �l�l�nyt,
	 * �s visszaadja a hozz�ad�s sikeress�g�t.
	 * 
	 * @param lt A t�bl�ra elfogadand� �s helyezend� �l�l�ny.
	 * @return hozz�ad�s sikeress�ge.
	 */
	public boolean accept(LivingThings lt) {
		try {
			livingThingsOnTile.add(lt);
		} catch (Exception e) {
			return false;
		}
		increaseCurrentLivingThings();
		return true;
	}

	/**
	 * T�r�lj�k a megadott �l�l�yt a t�bla �l�l�nyei k�z�l,
	 * �s visszaadja a t�rl�s sikeress�g�t.
	 * 
	 * @param lt A t�bl�r�l t�rlend� �l�l�ny.
	 * @return t�rl�s sikeress�ge.
	 */
	public boolean remove(LivingThings lt) {
		try {
			livingThingsOnTile.remove(lt);
		} catch (Exception e) {
			return false;
		}
		decreaseCurrentLivingThings();
		return true;
	}

	/**
	 * Vissza adja a stabil t�bl�n elf�r� emberek maxim�lis sz�m�t.
	 * Stabil eset�n ez mindig -1.
	 * A -1-es return �rt�k azt jelzi hogy nincs korl�t.
	 * 
	 * @return emberek maxim�lis sz�ma.
	 */
	public int getStabilityCount() {
		return -1;
	}



	@Override
	public boolean canPlace() {
		return true;
	}
	
	public void whatToDraw(Grap g) {
		if(snowLayer > 0)
			g.drawSnowyTile();
		else
			g.drawNakedTile();
		super.whatToDraw(g);
	}
}