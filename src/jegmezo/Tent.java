package jegmezo;

/** A sátor tipusú épületet reprezentálja*/
public class Tent extends Building {
	
	/**
	 * Az sátor konstruktora
	 * 
	 * @param t - A tile amire a sátor kerül
	 */
	Tent(Tile t){
		this.buildSpot = t;
	}
	/** 
	* Megmondja, hogy mi történik a sátorral, amikor egy viharban van.
	*
	*@return megmondja, hogy a vihar hatással, van-e a benne tartózkodókra.
	*/

	@Override
	public boolean hitByBlizzard()  {
		return false;
	}
	
	/** Megmondja hogy mi történik az sátorral ha jegesmedvetámadás éri. 
	*
	*@return megmondja, hogy a jegesmedvetámadás hatással volt-e a tileon állókra.
	*/
	public boolean hitByPolarBear() {
		return true;
	}
	
	public String draw() {
		String s = "Tent";
		return s;
	}
	@Override
	public void whatToDraw(Grap g) {
		// TODO Auto-generated method stub
		g.drawTent();
	}
}