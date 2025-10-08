package jegmezo;

/**
 * A lyuk tï¿½pusï¿½ jï¿½gtï¿½blï¿½t megvalï¿½sï¿½tï¿½ osztï¿½ly.
 */
public class Hole extends Tile {

	/**
	 * A paramï¿½terkï¿½nt kapott ï¿½lï¿½lï¿½nyt rï¿½teszi erre a tï¿½blï¿½ra, ï¿½s rï¿½gtï¿½n beledobja a vï¿½zbe.
	 * 
	 * @param lt A tï¿½blï¿½ra elfogadandï¿½ ï¿½s helyezendï¿½ ï¿½lï¿½lï¿½ny.
	 * @return az elfogadï¿½s sikeressï¿½ge.
	 */
	public boolean accept(LivingThings lt) {
		livingThingsOnTile.add(lt);
		snowLayer = 0;
		increaseCurrentLivingThings();
		lt.fallIntoWater();
		return true;
	}

	/**
	 * A paramï¿½terkï¿½nt kapott tï¿½blï¿½n lï¿½vï¿½ jï¿½tï¿½kos eltï¿½volï¿½tï¿½sï¿½ra szolgï¿½lï¿½ metï¿½dus.
	 * 
	 * @param lt A tï¿½blï¿½rï¿½l tï¿½rlendï¿½ ï¿½lï¿½lï¿½ny.
	 * @return a tï¿½rlï¿½s sikeressï¿½ge.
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
	 * Vissza adja a lyukon elfï¿½rï¿½ emberek maximï¿½lis szï¿½mï¿½t.
	 * Lyuk esetï¿½n ez mindig nulla mivel, rï¿½gï¿½tn befordul ha rï¿½lï¿½pnek.
	 * 
	 * @return emberek maximï¿½lis szï¿½ma.
	 */
	public int getStabilityCount() {
		return 0;
	}

	/**
	 * A mezï¿½ hï¿½vihar ï¿½rintkezï¿½se estï¿½n, bekï¿½vetkezï¿½ dolgokat megvalï¿½sï¿½tï¿½ metï¿½dus.
	 * Ha a jukon nincs jï¿½tï¿½kos akkor a hï¿½vihar nï¿½veli a hï¿½rï¿½teget 1-el, ha viszont van rajta ï¿½lï¿½lï¿½ny,
	 * akkor a lyuk beszakattnak vesszï¿½k ï¿½s hï¿½rï¿½teg nem nï¿½het rajta.
	 * 
	 * @return a hï¿½vihar ï¿½rintï¿½sï¿½nek sikeressï¿½gï¿½t adja vissza
	 */
	public boolean hitByBlizzard() {
		if(currentLivingThingsOnTile == 0) {
			increaseSnow(1);	
		}
		else {
			for(LivingThings lt : livingThingsOnTile) {
				lt.hitByBlizzard();
			}
		}
		return true;	
	}

	/**Biztosítja, hogy ne tudjun játékos lyukban kezdeni*/
	@Override
	public boolean canPlace() {
		return false;
	}
	
	/**A lyuk megfelelõ kirajzolását biztosítja*/
	public void whatToDraw(Grap g) {
		if(NumberOfPlayersOnTile != 0) {
			super.whatToDraw(g);
			g.drawPlayerCount(NumberOfPlayersOnTile);
		}else {
			if(snowLayer == 0) {
				super.whatToDraw(g);
			}else {
				g.drawSnowyTile();
				g.drawSnowCount(snowLayer);
			}
		}
	}
}