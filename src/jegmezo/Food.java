package jegmezo;
/** A kiásható ételt reprezentálja. */
public class Food extends Item {
    /** Ez a változó dönti el, hogy az étel mennyit gyógyit egy játékoson*/
	private int nutrition = 1;

	@Override
	public void use(Player p) {}
	
	/**
	 * Kiássa és felhasználja az ételt.
	 * @param p - a játékos aki kiásta az ételt
	 */
	@Override
	public void digOutBy(Player p) {
		Game.sidepanelUpdate("+1 Heatpoint");
		p.addHeatPoint(nutrition);
	}

	/**
	 * Az itemet a játékosnak kirajzoló metódus
	 */
	@Override
	public String draw() {
		String s = "Etel";
		return s;
	}

}