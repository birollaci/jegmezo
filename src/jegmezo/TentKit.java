package jegmezo;
public class TentKit extends Item {
	
	/**
	 * Létrehoz egy sátor objektumot
	 * @param p - a játékos, aki használja a sátrat.
	 */
	@Override
	public void use(Player p) {
		Tile t = p.tileUnderLivingThings;
		Tent tent = new Tent(t);
		Building b = tent;
		t.createBuilding(b);
	}
	/**
	 * A paraméterként kapott playernek az item listájához hozzáadja, ezt az itemet
	 * @param p - a játékos aki kiássa
	 */
	@Override
	public void digOutBy(Player p) {
		Game.sidepanelUpdate("TentKit aso found");
		p.itemList.add(this);
	}
	
	/**
	 * Az itemet a játékosnak kirajzoló metódus
	 */
	@Override
	public String draw() {
		String s = "Sator";
		return s;
	}

	public void whatToDraw(Grap g) {
		// TODO Auto-generated method stub
		
	}
}