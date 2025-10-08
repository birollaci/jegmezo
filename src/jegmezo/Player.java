package jegmezo;
import java.util.*;

/** A játékosokat reprezentáló osztály*/
public abstract class Player extends LivingThings {

	/**A játékosnál lévő itemek gyüjteménye*/
	protected List<Item> itemList = null;
	/**A játékos fagy ellenállását jelzi*/
	protected int heatPoint;
	/**Jelzi, hogy a játékos mennyi akciót hajthat végre a körben még*/
	protected int workPoints = 4;
	/**Megmondja hogy a játékos képes-e megfuladni*/
	protected boolean isDrownProof = false;
	/** A game osztályt, melynek a játékos része reprezentálja*/
	protected Game g;
	
	/**
	 *A Player osztály konstruktora. 
	 *  
	 *  @param g a game, amelynek a játékos része.
	 *  @param t a Tile amelyen a játékos áll.
	 *  @param n a j�t�kos neve
	 */
	public Player(String name, Game g, Tile t){
		this.name = name;
		this.g = g;
		this.tileUnderLivingThings = t;
		this.tileUnderLivingThings.increaseNumberOfPlayersOnTile();
		tileUnderLivingThings.accept(this);
		itemList = new ArrayList<Item>();
	}
	
	/**
	 * beállitja a játékos HeatPointját.
	 * @param amount megmondja, hogy mennyivel állitja a heatPont-ot.
	 */
	public void setHeatPoint(int amount) {
		this.heatPoint = amount;
	}
	/** A jatekos kepesseget hasznal*/
	public abstract void useAbility();
	
	

	/**
	 * A játékos ellapátolja a havat a Tile-ról.
	 * 
	 * @param effectiveness megmondja hogy hányasával tudja a játékos a havat ellapátolni.
	 */
	public void dig(int effectiveness) {
		if(tileUnderLivingThings.snowLayer > 0)
			tileUnderLivingThings.reduceSnow(effectiveness);
		else {
			Item i = tileUnderLivingThings.frozenItem;
			if(i != null) {
				boolean bol = true;
				String s = "";
				for(Item item : itemList) {
					if(item.draw().equals(i.draw())) {
						s = "Már van " + i.draw() + " itemed!";
						g.sidepanelUpdate(s);
						bol = false;
					}
				}
				if(bol) {
					i = tileUnderLivingThings.getItem();
					i.digOutBy(this);
				}
					
			}	
		}
	}
	/** A játékos megpóbálja fellőni a rakétát.*/
	public void fireFlareGun() {
		int players = this.tileUnderLivingThings.getNumberOfPlayersOnTile();
		if(Game.partFound() == 3 && players == g.getPlayers().size()) {
				g.sidepanelUpdate("Victory");
				Main.dialogExit("Victory");
				g.endGame();
				workPoints = 0;
		} else {
			g.sidepanelUpdate("Nem teljesul a feltetel");
		}
	}

	/**
	 * növeli a játékos HeatPointját.
	 * @param amount megmondja, hogy mennyivel növeli a HeatPointot.
	 */
	public void addHeatPoint(int amount) {

		heatPoint += amount;
	}


	/**
	 * csökenti a játékos HeatPointját.
	 * @param amount megmondja, hogy mennyivel csökenti a HeatPointot.
	 */
	public void removeHeatPoint(int amount) {

		this.heatPoint -= amount;
		 if(heatPoint<=0) {
			 g.gameOver();
		 }
			
	}

	/**
	 * Beállitja a játékos workPointját
	 * @param workPoint a beállitandó érték
	 */
	public void setWorkPoint(int workPoint) {

		this.workPoints = workPoint;
	}

	/**
	 * csökenti eggyela játékos workPointját.
	 * @param amount megmondja, hogy mennyivel csökenti a workPointját.
	 */
	public void reduceWorkPoint(int amount) {

		this.workPoints -= amount;
	}

	/**
	 * Beállitja hogy a játékos vizben van-e
	 * @param isInWater megmondja hogy a vizben van-e
	 */
	public void stanceWithWater(boolean isInWater) {
		this.inWater = isInWater;
	}
	/** Beállitja hogy a játékos rendelkezik rendelkezik búvárruhával*/
	public void dressUp() {
		this.isDrownProof = true;
	}
	/** növeli eggyel a játékos worPointját.*/
	public void increaseWorkPoint() {

		this.workPoints += 1;
	}
	
	/**
	 * Visszatér a Gamevel
	 * 
	 * @return a játék aminek a játékos része.
	 */
	public Game getGame() {
		return this.g;
	}
	
	/**
	 * A LivingThing egy szomszdos Tile-ra mozog.
	 * 
	 * @param destinantion - megadja, hogy hnyadik szomszdra mozogjon.
	 * @return visszatr azzal, hogy sikeres volt-e a mvelet.
	 */
	public boolean move(int destination) {
		destination--;
		
		if(tileUnderLivingThings.getNeighbor(destination) == null) 
		{
			return false;
		}
		tileUnderLivingThings.remove(this);
		tileUnderLivingThings.decreaseNumberOfPlayersOnTile();
		tileUnderLivingThings.getNeighbor(destination).accept(this);
		tileUnderLivingThings = tileUnderLivingThings.getNeighbor(destination);
		tileUnderLivingThings.increaseNumberOfPlayersOnTile();
		if(tileUnderLivingThings == Game.getPolarBear().tileUnderLivingThings)
			getGame().gameOver();
		Main.view.getMap().update();
		return true;
	}
	
	/**eltavolitja a parameterul kapott itemet
	 * @param item ay itme amit el akkarunk tavolitani
	 */
	public void removeItem(Item  item) {
		for(int i = 0; i< itemList.size(); i++) {
			if(itemList.contains(item)) {
				itemList.remove(item);
			}
		}
	}

	/**kirajzol�s�rt felel*/
	public void whatToDraw(Grap g, boolean b) {
		// TODO Auto-generated method stub
		
	}
}