package jegmezo;
import java.util.*;

/**
 * A j�gmez�n elhelyezked� t�bl�kat megval�s�t� oszt�ly.
 */
public abstract class Tile implements BlizzardHit, PolarBearHit, Drawable{

	/**
	 * A tile neve
	 */
	private String name;
	
	/**
	 * A t�bl�nak a szomsz�dainak list�ja.
	 */
	protected List<Tile> neighbors;
	
	/**
	 * A t�bl�ba fagyott item, amit a j�t�kos megszerezhet.
	 */
	protected Item frozenItem;
	
	/**
	 * A t�bl�n elhelyezked� �l�l�nyel list�ja.
	 */
	protected List<LivingThings> livingThingsOnTile;
	
	/**
	 * A t�bl�nak az �p�tm�nye, ha null akkor nincs rajta �p�tm�ny.
	 */
	protected Building building;
	
	/**
	 * A t�bl�n tal�lhat� h� mennyis�ge, r�tegekben m�rve.
	 */
	protected int snowLayer;
	
	/**
	 * A t�bl�n tal�lhat� �l�l�nyek sz�ma.
	 */
	protected int currentLivingThingsOnTile;
	
	/**
	 * A t�bl�n tal�lhat� j�t�kosok sz�ma.
	 */
	protected int NumberOfPlayersOnTile;
	
	/**
	 * A vihart által való ütközést jelző boolean
	 */
	private boolean gonnaBeHitByBlizzard;
	
	/**
	 * A t�bla konstruktora
	 */
	public Tile() {
		neighbors = new ArrayList<Tile>();
		livingThingsOnTile = new ArrayList<LivingThings>();
		snowLayer = new Random().nextInt(6);
		building = null;
		gonnaBeHitByBlizzard = false;
	}
	
	/**
	 * A gonnaBeHitByBlizzard settere
	 * @param b az érték
	 */
	public void setGonnaBeHitByBlizzard(boolean b) {
		gonnaBeHitByBlizzard = b;
	}
	
	/**
	 * A param�terk�nt kapott �l�l�ny t�bl�ra elfogad�s�ra �s elhelyez�s�re haszn�lt met�dus absztrakt deklar�ci�ja.
	 * 
	 * @param lt A t�bl�ra elfogadand� �s helyezend� �l�l�ny.
	 */
	public abstract boolean accept(LivingThings lt);
	
	/**
	 * A param�terk�nt kapott �l�l�ny t�bl�r�l val� t�rl�s�re haszn�lt met�dus absztrakt deklar�ci�ja.
	 * 
	 * @param lt A t�r�lni k�v�nt �l�l�ny.
	 * @return a t�rl�s sikeress�ge.
	 */
	public abstract boolean remove(LivingThings lt);
	
	/**
	 * A t�bl�n elf�r� �l�l�nyek maxim�lis sz�m�t visszaad� met�dus absztakt deklar�ci�ja.
	 * 
	 * @return a t�bl�n elf�r� �l�l�nyek maxim�lis sz�ma.
	 */
	public abstract int getStabilityCount();

	/**
	 * Hozz�adja a szomsz�dok list�j�hoz, a param�terk�nt kapott t�bl�t.
	 * 
	 * @param t a hozz�adand� t�bla.
	 */
	public void addNeighbor(Tile t) {
		neighbors.add(t);
	}
	
	/**
	 * Visszaadja a szomsz�dos t�bl�kat, egy lista form�ly�ban.
	 * 
	 * @return szomsz�dok list�ja.
	 */
	public List<Tile> getNeighbors() {
		return neighbors;
	}

	/**
	 * A kapott param�terrel, lecs�kkenti a j�gt�bl�n l�v� h�mennyis�get.
	 * 
	 * @param amount cs�kken�s mennyis�ge.
	 */
	public void reduceSnow(int amount) {
		if(snowLayer >= amount )
		snowLayer -= amount;
		else if(snowLayer < amount)
			snowLayer = 0;
	}

	/**
	 * Megn�veli a kapott mennyis�ggel, a t�bl�n l�v� h� mennyis�g�t.
	 * @param amount megn�vel�s m�rt�ke
	 */
	public void increaseSnow(int amount) {
		snowLayer += amount;
	}

	/**
	 * Visszaadja a param�terk�nt kapott sorsz�mmal el�tott szomsz�dot.
	 * 
	 * @param neighborN a szomsz�d sorsz�ma.
	 * @return az adott sorsz�m� szomsz�d.
	 */
	public Tile getNeighbor(int neighborN) {
	    if(neighbors.size()-1 <neighborN)
            return null;
		return neighbors.get(neighborN);
	}
	
	/**
	 * N�veli 1-el a t�bl�n tart�zkod� �l�l�nyek sz�m�t.
	 */
	public void increaseCurrentLivingThings() {
		currentLivingThingsOnTile++;
	}

	/**
	 * Cs�kkenti 1-el a t�bl�n tart�zkod� �l�l�nyek sz�m�t.
	 */
	public void decreaseCurrentLivingThings() {
		if(currentLivingThingsOnTile > 0)
			currentLivingThingsOnTile--;
	}
	
	/**
	 * Vissza adja a t�bl�n tal�lhat� �ssze �l�l�nyt, egy lista form�ly�ban.
	 * 
	 * @return a t�bl�n tal�lhat� �l�l�nyek list�ja.
	 */
	public List<LivingThings> getLivingThings() {
		return livingThingsOnTile;
	}

	/**
	 * Be�ll�tja a t�bl�nak az building slot-j�t, a param�terk�nt kapott �p�tm�nytre.
	 * 
	 * @param b a t�bl�ra �p�tend� �p�tm�ny.
	 */
	public void createBuilding(Building b) {
		building = b;
	}

	/**
	 * Vissza adja, �s t�rli a j�gt�bl�nba fagyott eszk�zt, ha a j�t�bl�n nincs h�r�teg.
	 *  
	 * @return a t�bl�ba vagyott eszk�z, null ha az eszk�zt nem lehet kiszedni.
	 */
	public Item getItem() {
		if(snowLayer == 0 && frozenItem != null) {
			Item i = frozenItem;
			frozenItem = null;
			return i;
		}
		return null;
	}

	/**
	 * Vissza adja a t�bl�n �ll� j�t�kosok sz�m�t.
	 * 
	 * @return a t�bl�n �ll� j�t�kosok sz�ma.
	 */
	public int getNumberOfPlayersOnTile() {
		return NumberOfPlayersOnTile;
	}

	/**
	 * Megn�veli a t�bl�n tart�zkod� j�t�kosok sz�m�t.
	 */
	public void increaseNumberOfPlayersOnTile() {
		NumberOfPlayersOnTile++;
	}

	/**
	 * Cs�kkenti a t�bl�n tart�zkod� j�t�kosok sz�m�t.
	 */
	public void decreaseNumberOfPlayersOnTile() {
		if(NumberOfPlayersOnTile > 0)
			NumberOfPlayersOnTile--;
	}
	
	
	/**
	 * A tile-on lévő építményt visszaadja.
	 * Ha a visszatérési érték null akkor nincs épület, a táblán.
	 * 
	 * @return building, a tileon lévő építmény
	 */
	public Building getBuilding() {
		return building;
	}
	
	/**
	 * Jegesmedve a tile-ra hatott tevékenységét megvalósítú metódus
	 * 
	 * @return Jegesmedve tevékenységének sikeressége
	 */
	public boolean hitByPolarBear() {
		if(building == null) {
			for(LivingThings lt : livingThingsOnTile) {
				lt.hitByPolarBear();
			}
		}
		else {
			if(building.hitByPolarBear()) {
				for(LivingThings lt : livingThingsOnTile) {
					lt.hitByPolarBear();
				}
			}
		}
		
		return true;
	}
	
	/**
	 * A name settere
	 */
	void setName(String _name) {
		name = _name;
	}
	
	String getName() {
		return name;
	}
	public abstract boolean canPlace();
	/**A kirajzol�s�rt felel�s
	 * @param g a grap oszt�ly, amelyben dolgozunk
	 * */
	public void whatToDraw(Grap g) {
		if(!livingThingsOnTile.isEmpty()) {
			LivingThings lt = livingThingsOnTile.get(0);
			for(LivingThings l : livingThingsOnTile) {
				if(l.equals(Game.getCurrentPlayer()) && Game.getCurrentPlayer().workPoints > 0) {
					lt = l;
				}
			}
			lt.whatToDraw(g);
		}
		if(snowLayer > 0)
			g.drawSnowCount(snowLayer);
		if(snowLayer == 0)
			if(frozenItem != null)
				g.drawItem();
		if(NumberOfPlayersOnTile > 1)
			g.drawPlayerCount(NumberOfPlayersOnTile);
		if(building != null)
			building.whatToDraw(g);
		if(gonnaBeHitByBlizzard)
			g.drawBlizzard();
		
	}
}