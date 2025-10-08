package jegmezo;

/**
 * Az instabil j�gt�bl�t megval�s�t� oszt�ly.
 */
public class Unstable extends Tile {

	private int maxLivingThings;
	
	/**
	 * Alap kontruktor
	 */
	public Unstable() {};
	
	/**
	 * Konstruktor ami paraméterként kap egy maximum limitet
	 * @param max MaxPlayer Count
	 */
    public Unstable(int max) {
        maxLivingThings = max;
    }

	/**
	 * A h�vihar k�vetkezm�nyeit v�grehajht� met�dus.
	 * N�veli a h�r�teget 1-el, ha a t�bl�n �p�tm�ny �ll akkor az �l�l�nyek nem szenvednek a h�vihart�l,
	 * viszont ha nincs akkor igen. 
	 * �p�let csak akkor lehet ha az emberek sz�ma nem nagyobb mint a maximum.
	 * Maximum l�tsz�m t�ll�p�s�vel az �p�let �sszeomlik.
	 * 
	 * @return a h�vhar sikeress�ge
	 */
	public boolean hitByBlizzard() {
		increaseSnow(1);
		if(building != null) {
			if(!building.hitByBlizzard()) {
				for(LivingThings lt : livingThingsOnTile) {
					lt.hitByBlizzard();
				}
			}
		}
		else{
			for(LivingThings lt : livingThingsOnTile) {
				lt.hitByBlizzard();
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
		if(currentLivingThingsOnTile > maxLivingThings) {
			building = null;
			snowLayer = 0;
			frozenItem = null;
			for(LivingThings living : livingThingsOnTile) {
				living.fallIntoWater();
			}
		}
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
	 * Vissza adja az unstabil t�bl�n elf�r� emberek maxim�lis sz�m�t.
	 * 
	 * @return emberek maxim�lis sz�ma.
	 */
	public int getStabilityCount() {
		return maxLivingThings;
	}



	@Override
	public boolean canPlace() {
		
		return true;
	}

	@Override
	public void whatToDraw(Grap g) {
		if(currentLivingThingsOnTile <= maxLivingThings) {
			if(snowLayer > 0)
				g.drawSnowyTile();
			else
				g.drawNakedTile();
		}else {
			g.drawHole();
		}
		super.whatToDraw(g);
	}
}