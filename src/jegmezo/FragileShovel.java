package jegmezo;
/**
 * Ez reprezentálja a törékeny ásót
 */
public class FragileShovel extends Shovel {

	private int effectiveness = 2;
	
	/**
	 * Ez a változó  mutatja, hogy hány 
	 * alkalommal használható a törékeny ásó
	 */
	private int durability = 3;
	/**
	 * Csökkenti a törékeny ásó 
	 * durability változóját egy ponttal,
	 * amennyiben lehetséges ez.
	 */
	public void reduceDurability() {
		if (durability > 0)
			durability --;
			
		else {
			System.out.println("A törékeny ásó nem használható");
			return;
		}
	}
	/**
	 * 2-re lltja user jtkos ssi hatkonysgt.
	 * @param a jĂˇtĂ©kos, aki hasznĂˇlja az ĂˇsĂłt.
	 */
	@Override
	public void use(Player user) {
		if(durability > 0)
			user.getTile().reduceSnow(effectiveness);
		reduceDurability();
		if(durability == 0)
			user.removeItem(this);
	}
	/**
	 *Meghvja a use()-t hogy felhasznlja az st.
	 * @param a jĂˇtĂ©kos aki kiĂˇssa
	 */
	@Override
	public void digOutBy(Player p) {
		Game.sidepanelUpdate("Torekeny aso found");
		p.itemList.add(this);
	}
	
	/**
	 * Az itemet a játékosnak kirajzoló metódus
	 */
	@Override
	public String draw() {
		String s = "Torekeny aso";
		return s;
	}

}