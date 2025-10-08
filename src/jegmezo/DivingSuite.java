package jegmezo;
/** A búvárruha amit a játékos felvesz. */
public class DivingSuite extends Item {
	
	/**
	 * A tárgy aktív tulajdonságát valósítja meg, 
	 * ennél az item-nél ez a metódus nem implementál semmit.
	 */
	@Override
	public void use(Player p) {
	}
	/**
	 *A p játékos felvesza a búvár ruhát.
	 * @param p az a játékos aki kiásta
	 */
	@Override
	public void digOutBy(Player p) {
		Game.sidepanelUpdate("Buvarruha found");
		p.dressUp();
	}
	
	/**
	 * Az itemet a játékosnak kirajzoló metódus
	 */
	@Override
	public String draw() {
		String s = "Buvarruha";
		System.out.println(s);
		return s;
	}

	
}