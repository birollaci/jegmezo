package jegmezo;

/** Azokat a jtkosokat reprezentlja, akit az eszkim osztlyba tartoznak.*/
public class Eskimo extends Player implements EskimoAbility {

	/**
	 *A Eszkim osztly konstruktora. 
	 *  
	 *  @param g a game, amelynek a jtkos rsze.
	 *  @param t a Tile amelyen a jtkos ll.
	 *  @param n a Jtkos kezd hPontjai.
	 */
	Eskimo(String name, Game g,Tile t) {
		super(name,g, t);
		this.setHeatPoint(5);
		
	}

	/** Megmondja mi trtnik az eszkimval, ha hviharba kerl */
	@Override
	public boolean hitByBlizzard() {
		this.removeHeatPoint(1);
		return true;
	}
	
	/** Az eszkim sajt kpessge melynek segitsgvel ltrehoz egy iglut a Tile-on*/
	@Override
	public void eAbility() {
		this.getTile().createBuilding(new Iglu(this.getTile()));
	}
	/** Megmondja hogy mi trtnik a eskimval, ha vizbe esik*/
	@Override
	public void fallIntoWater() {
		this.inWater = true;
		
	}
	
	/**
	 * Ez trtnik akkor, amikor az Eskimt megprbljk megmenteni.
	 * 
	 * @param tile a tile amin a megment ll.
	 */
	@Override
	public void rescue(Tile tile) {
		this.tileUnderLivingThings.decreaseNumberOfPlayersOnTile();
		this.tileUnderLivingThings.remove(this);
		this.inWater = false;
		tile.accept(this);
		tile.increaseNumberOfPlayersOnTile();
		this.tileUnderLivingThings = tile;
	}
	/**
	 * Találkozik a jegesmedvével, amely megöli és elhozza a játék végét
	 */
	@Override
	public boolean hitByPolarBear() {
		g.gameOver();
		return false;
	}

	/**
	 * A eskimo képeségét használja. (Iglut épít)
	 */
	@Override
	public void useAbility() {
		eAbility();
	}

	/**
	 * eskimo grafikus elem kirajzolásáért felelõs metódus
	 * param g a rajzoló osztály
	 */
	@Override
	public void whatToDraw(Grap g) {
		boolean b = false;
		if(Game.getCurrentPlayer().equals(this))
			b = true;
		g.drawEskimo(b);
	}
}