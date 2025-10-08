package jegmezo;

/**Minden l s mozg dolgot reprezentl a jgmezn*/
public abstract class LivingThings implements BlizzardHit,PolarBearHit, Drawable {
	/**A tile amin a jtkos ll*/
	protected Tile tileUnderLivingThings;
	/**A jtkos vizhez val viszonya */
	protected boolean inWater;

	/** A LivingThings neve*/
	protected String name;
	
	/**Vissza adja a nevet*/
	public String getName() {return name;}
	/** Beallitja a livingthings nevet a kapott parameterre 
	 *@param name a nev; 
	 */
	public void setName(String _name) {name = _name;}
	
	/**
	 * A LivingThing egy szomszdos Tile-ra mozog.
	 * 
	 * @param destinantion - megadja, hogy hnyadik szomszdra mozogjon.
	 * @return visszatr azzal, hogy sikeres volt-e a mvelet.
	 */
	public abstract boolean move(int destination);
	/**
	 * Viszaadja azt a Tile-t, amelyiken a LivingTHingsz ll.
	 * 
	 * @return A Tile, amin ll.
	 */
	public Tile getTile() {
		return this.tileUnderLivingThings;	}

	/**
	 * Megmondja, hogy mi trtnik akkor amikor a LivingThings vizbe kerl.
	 */
	public abstract void fallIntoWater();

	/**
	 * Megmondja, hogy mi trtnik akkor amikor a LivingtThingset megprbljk megmenteni.
	 * @param tile a tile, amin a megment ll
	 */
	public abstract void rescue(Tile tile);

	/**
	 * megmondja a hogy a LivingThings vizben van-e.
	 * @return visszatr a jtkos vizhez viszonyitott viszonyval.
	 */
	public boolean getInWater() {
		return this.inWater;
	}

	/** 
	* Megmondja, hogy mi trtnik a LivingThingssel, amikor egy viharban van.
	*
	*@return megmondja, hogy a vihar el-e találta a játékost.
	*/
	@Override
	public abstract boolean hitByBlizzard();
	public abstract boolean hitByPolarBear();
	public void whatToDraw(Grap g) {
		// TODO Auto-generated method stub
		
	}
}