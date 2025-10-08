package jegmezo;

import java.util.List;

public class Rope extends Item {
    /**
	 * A játékos használja a kötelet.
	 * @param p - az a jatékos aki használja a kötelet.
	 */
	@Override
	public void use(Player p) {
		List<Tile> t = p.tileUnderLivingThings.getNeighbors();
		t.add(p.getTile());
		for(int i = 0; i < t.size(); i++){
			for(int s=0; s< t.get(i).getLivingThings().size();s++)
			{
				if(t.get(i).getLivingThings().get(s).inWater == true)
					t.get(i).getLivingThings().get(s).rescue(p.tileUnderLivingThings);
			}
		}
	}
	
	/**
	 * Hozzáad a játékos felszereléseihez egy kötelet.
	 * @param p játékos aki kiásta
	 */
	@Override
	public void digOutBy(Player p) {
		Game.sidepanelUpdate("Kotel found");
		p.itemList.add(this);
	}
	
	/**
	 * Az itemet a játékosnak kirajzoló metódus
	 */
	@Override
	public String draw() {
		String s = "Kotel";
		return s;
	}
	
}