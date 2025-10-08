package jegmezo;
public abstract class Item {

	/**
	 * Felhasználja user játékos az adott felszerelést.
	 * @param user az aktuális felhasználó
	 */
	public abstract void use(Player user);

	/**
	 * Azoknál a felszereléseknél, amelyek azonal használatosak meghívja a use() függvényt
	 * Azoknál a felszereléseknél, amelyek nem azonal használatosak, akkor a játékos felszereléseihez adja az adott felszerelést.
	 * @param p az aktuális játékos
	 */
	public abstract void digOutBy(Player p);
	
	/**
	 * Az item ki�r�s�hoz haszn�ljuk
	 * SidePanel
	 * @return
	 */
	public abstract String draw();

}