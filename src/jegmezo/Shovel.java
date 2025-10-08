package jegmezo;
/**
 * Ez reprezentálja a lapátot
 */
public class Shovel extends Item {

	/**
	 * A lapát által egy munka egységgel lapátolható hó mennyisége
	 */
	private int effectiveness = 2;
	/**
	 * a játékos havat hány
	 * @param p - a játékos, aki használja az ásót.
	 */
	@Override
	public void use(Player p) {
		p.getTile().reduceSnow(effectiveness);
	}
	/**
	 * Hozzáadja a player item listájához a megtalált ásót.
	 * @param p - a játékos aki kiássa
	 */
	@Override
	public void digOutBy(Player p) {
		Game.sidepanelUpdate("Aso found");
		p.itemList.add(this);
	}
	
	/**
	 * Az itemet a játékosnak kirajzoló metódus
	 */
	@Override
	public String draw() {
		String s = "Aso";
		return s;
	}

}