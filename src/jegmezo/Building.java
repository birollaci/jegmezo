package jegmezo;

/** a jégtáblákon található épületeket reprezentáló osztály*/
public abstract class Building implements BlizzardHit, Drawable{
	
	/** a Tile amin az épület elhelyezkedik */
	protected Tile buildSpot = null;

	/**
	 * Bellítja, hogy melyik Tile-on található az építmény.
	 * @param t - a Tile amire az épület kerül.
	 */
	public void setTile(Tile t) {
		this.buildSpot = t;
	}
	/** Megmondja hogy mi törtnik az épletben ha viharba kerül. 
	*
	*@return megmondja, hogy a vihar hatással volt-e a tileon állókra.
	*/
	public abstract boolean hitByBlizzard();
	
	/** Megmondja hogy mi történik az épletben ha jegesmedvetámadás éri. 
	*
	*@return megmondja, hogy a jegesmedvetámadás hatással volt-e a tileon állókra.
	*/
	public abstract boolean hitByPolarBear();

}