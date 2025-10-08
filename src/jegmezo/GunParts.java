package jegmezo;
/**A jelzőrakéta részeit reprezentálja*/
public class GunParts extends Item {
   
	@Override
	public void use(Player user) {}
	/**
	 * Hozzáad a játékos felszereléseihez egy fegyverdarabot.
	 * @param p - a játékos aki kiásta
	 */
	@Override
	public void digOutBy(Player p) {
		Game.increasePartFound();
		Game.sidepanelUpdate("Gun part found");
	}
	
	/**
	 * Az itemet a játékosnak kirajzoló metódus
	 */
	@Override
	public String draw() {
		String s = "Jelzoraketa";
		return s;
	}
	

}