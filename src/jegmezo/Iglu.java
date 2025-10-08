package jegmezo;

/** Az Iglu tipusú épületet reprezentálja*/
public class Iglu extends Building {
	
	/**
	 * Az iglu konstruktora
	 * 
	 * @param t A tile amire az iglu kerül
	 */
	Iglu(Tile t){
		this.buildSpot = t;
	}
	
	/** 
	* Megmondja, hogy mi történik a igluval, amikor egy viharban van.
	*
	*@return megmondja, hogy a vihar hatással,van-e a benne tartózkodókra.
	*/
	@Override
	public boolean hitByBlizzard()  {
		return false;
	}
	
	/** Megmondja hogy mi történik az épületben ha jegesmedvetámadás éri. 
	*
	*@return megmondja, hogy a jegesmedvetámadás hatással volt-e a tileon állókra.
	*/
	public boolean hitByPolarBear() {
		return false;
	}
	
	/**Az iglu haszn�lat�t jelzi a j�t�kosnak a sidepanelen*/
	public String draw() {
		String s = "Iglu";
		return s;
	}
	
	/**Az iglu kirajzol�s�t biztos�tja*/
	@Override
	public void whatToDraw(Grap g) {
		// TODO Auto-generated method stub
		g.drawIglu();
	}
	
}