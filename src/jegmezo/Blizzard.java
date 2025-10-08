package jegmezo;

import java.util.List;
import java.util.Random;

/** Ez az oszt�ly foglalkozik a h�vihar ir�ny�t�s�val, �s t�rolja hozz� a fontos adatokat. */
public class Blizzard {

	/** T�rolja, hogy h�ny k�r m�lva �rkezik a h�vihar */
	private int remainingTime;
	/** H�viharok centruma */
	private Tile epicenter;
	
	/*default konstruktor*/
	public Blizzard() {
		setRemainingTime();
		epicenter = null;
		if(epicenter == null)
			while((epicenter = Field.getRandomTile()).getNeighbors().isEmpty()) {}
	}
	/*default konstruktor
	 * @param i hogy hány kör mulva jön a vihar. 
	 */
	public Blizzard(int i) {
		remainingTime = i;
	}
	
	/** Megvizsg�lja a k�r elej�n l�v� adatokat, �s az szerint ir�ny�tja a vihart */
	public void refreshBlizzard() {
		
		if(epicenter == null)
			while((epicenter = Field.getRandomTile()).getNeighbors().isEmpty()) {}
		
		decreaseRemainingTime();
		List<Tile> listTile = epicenter.getNeighbors();
		if(remainingTime == 2) {
			Game.sidepanelUpdate("Jön a vihar");
			epicenter.setGonnaBeHitByBlizzard(true);
			for(Tile t : epicenter.getNeighbors())
				t.setGonnaBeHitByBlizzard(true);
		}
		if(epicenter != null && remainingTime == 0) {
			Game.sidepanelUpdate("Itt volt a vihar!!!");
			epicenter.hitByBlizzard();
			
			
				
			for(int i = 0; i<listTile.size(); i++) {
				listTile.get(i).hitByBlizzard();
				listTile.get(i).setGonnaBeHitByBlizzard(false);
			}
			epicenter.setGonnaBeHitByBlizzard(false);
			setRemainingTime();
			epicenter = null;
		}
		
	}
	
	/** Cs�kkenti a h�vihar �rkez�s�ig eltel� k�r�k sz�m�t */
	public void decreaseRemainingTime() {
		if(remainingTime > 0)
			remainingTime--;
	}
	
	/** Be�ll�tja a remainingTime-ot egy random id�pontra. */
	public void setRemainingTime() {
		Random rand = new Random();
		remainingTime = 3;
	}

	/**
	 * 
	 * @param tile a epicentrum k�zepe
	 */
	public void setEpicenter(Tile tile) {

		this.epicenter = tile;
	}

}