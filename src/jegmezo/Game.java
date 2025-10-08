package jegmezo;
import java.awt.event.WindowEvent;
import java.util.*;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

/** Az egész j�tékot futtató fő oszt�ly. */
public class Game {

	/** A j�tékosok �ltal ki�sott GunPartok mennyisége. */
	private static int dugOutGunParts;
	/** az egy ugyanazon a tileon tartózkodó j�tékosok sz�m�t adja vissza. */
	public int onSameTile;
	/** J�tékosok list�ja */
	private List<Player> players;
	/**A p�lya fel�p�t�s*/
	private Field field;
	/** aktu�lis j�tékos */
	private static Player currentPlayer;
	/** Megmondja, hogy vége-e van a játéknak*/
	boolean gameIsNotOver;
	
	 /**A medve*/
	static PolarBear polarBear;
	/**A vihar*/
	Blizzard blizzard;
	
	
	
	/**
	 * Game konstruktor
	 * @param f a p�lya fel�p�t�se
	 * */
	public Game(Field f) {
		Tile t = new Stable();
		players = new ArrayList<Player>();
		dugOutGunParts = 0;
		field =  f;
	}
	
	/**a field gettere*/
	public Field getField() {
		return field;
	}
	
	
	/**
	 * Új játékos a játékos listához való hozzáadó metódus
	 * @param p hozzáadandó játékos
	 */
    public void addPlayer(Player p) {
    	players.add(p);
    	if(players.size() == 1)
    		currentPlayer = players.get(0);
    }
    
    /**A polarbear settere*/
    public void addPolarBear(PolarBear p) {
    	polarBear = p;
    }

	/** �?tv�lt a következő körre. */
	public void nextRound() {
		//currentPlayer.setWorkPoint(1);
		//setNextPlayer();
	}
	/**Az els� als� ablak ki�r�st biztos�tja*/
   public static void sidepanelUpdate() {
		SidePanel sidep1 = Main.view.getSidePanel(1);
		sidep1.writePanel(currentPlayer.name, currentPlayer.workPoints, currentPlayer.heatPoint, partFound());	
	}
   /**Az els� k�t als� ablak ki�r�st biztos�tja*/
	public static void sidepanelUpdate(String s) {
		SidePanel sidep1 = Main.view.getSidePanel(1);
		sidep1.writePanel(currentPlayer.name, currentPlayer.workPoints, currentPlayer.heatPoint, partFound());
		SidePanel sidep2 = Main.view.getSidePanel(2);
		sidep2.writePanel(s);
	}
	
	
	/** Befejezi a j�tékot. */
	public void endGame() {
		gameIsNotOver = false;
	}

	/** 
	 * Visszatér a megtal�lt GunParts-ok sz�m�val.
	 *  
	 * @return GunParts-ok sz�ma
	 */
	public static int partFound() {
	    return dugOutGunParts;
	}

	/** 
	 * A current player getter metódusa.
	 * 
	 * @return aktu�lis j�tékos
	 */
	public static Player getCurrentPlayer() {
		return currentPlayer;
	}

	/** A currentplayer-t �tv�ltja a sorban következőre. */
	public void setNextPlayer() {
		int index = players.indexOf(currentPlayer);
		if(index + 1 >= players.size())
		{	
			Random r = new Random();
			currentPlayer = players.get(0);
			blizzard.refreshBlizzard();
			polarBear.move(r.nextInt(4)+1);
		}
		else
			currentPlayer = players.get(index+1);
		currentPlayer.setWorkPoint(4);
		sidepanelUpdate();
	}
	
	/** Viszatér a j�tékban résztvevő j�tékosokkal. */
	public Collection<Player> getPlayers() {
		return players;
	}

	/**
	 * Az onSameTile settere
	 * 
	 * @param i
	 */
	public void setOnSameTile(int i) {
		onSameTile = i;
	}
	
	/** növeli az onSameTile-t eggyel. */
	public void increaseOnSameTile() {
		onSameTile ++;
	}
	/** az onSameTile gettere. */
	public int getOnSameTile() {
		return onSameTile;
	}
	
	/** a j�ték elvesztéséért felelős metódus. */
	public void gameOver() 
	{
		Main.view.map.update();
		sidepanelUpdate("Death");
		Main.dialogExit("Game Over");
	}
		
		
		  
		

	/** A dugOutGunParts-ot növeli. */
	public static void increasePartFound() {
		dugOutGunParts ++;
	}
	
	/** Visszadja a paraméterként megadott nevü játékost
	 * @param name a játékso neve
	 * */
	public Player getPlayer(String name) 
	{
		for(int i = 0; i < players.size(); i++)
		{
			if(players.get(i).getName() == name)
				return players.get(i);
		}
		return null;
	}
	/** Létrehoz egy blizzardot
	 * @param a blizzard
	 * */
	public void createBlizzard(Blizzard b) {
		blizzard = b;
	}
	
	
	
	/**beallitja a jatek vege valtozot*/
	public void setgameIsOver() { 
		gameIsNotOver = false;}
	public boolean getGameIsOver() {
		return gameIsNotOver;
	}
	/**A polarbear getere*/
	public static PolarBear getPolarBear() {
		return polarBear;
	}
}