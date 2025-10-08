package jegmezo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.swing.JFrame;


/**
 * A j�gmez�t megval�s�t� oszt�ly
 */
public class Field {
	/**
	 * A j�gmez�n tal�lhat� t�bl�k list�ja.
	 */
	static List<Tile> tiles;
	
	/**A oszlopok sz�ma (hopsz)*/
	int Mrow = 9;
	/**A sorok sz�ma (hopsz)*/
	int Mcolumn = 5;
	/**A maxim�lis h�menyis�g*/
	int maxSnow = 5;
	
	/**
	 * J�gt�bla konstruktora, itt t�rt�ni a t�bl�k kre�l�sa �s azoknak szomsz�daiknak kioszt�sa.
	 * 
	 */
	public Field() {
		tiles = new ArrayList<Tile>();
		genMap();
	}
	/**
	 * Vissza ad egy Tilet a param�terek alapj�n
	 * @param r sor
	 * @param c oszlop
	 * */
	public Tile getTile(int r, int c) {
		return tiles.get( r * (Mrow + 2) + c);
	}
	/**Az Mrow getter f�ggv�nye*/
	public int getMrow() {
		return Mrow;
	}
	/**Az Mcolumn getter f�ggv�nye*/
	public int getMColumn() {
		return Mcolumn;
	}
	/**
	 * Legener�lja a p�ly�t
	 * */
	public void genMap() {
		Random rand = new Random(); 
		int Rint;
		
		for(int row = 0; row < Mrow+2; row++ ) {
			for(int column= 0; column < Mcolumn+2; column++ ) {
				String name = row+""+column;
				
				if(row == 0 || row == (Mrow+1)  || column == 0 || column == (Mcolumn+1)) {
					createField(name,"h",0);
				}
				else {
					Rint = rand.nextInt(100);
					if(Rint<60) {
						createField(name,"s",rand.nextInt(maxSnow));
					} 
					else if(Rint>=60 && 90>Rint) {
						createField(name,"u",rand.nextInt(maxSnow));
					}
					else if(90<=Rint) {
						createField(name,"h", rand.nextInt(maxSnow)+1);
					}
				}
			}
		}
		
		Tile t = null;
		List<String> neigh = new ArrayList<String>();
		for(int row = 0; row < Mrow+2; row++ ) {
			for(int column= 0; column < Mcolumn+2; column++ ) {
				if(row!=0 && row != Mrow+1 && column!=0 && column!=Mcolumn+1) {
					t = tiles.get((row*(Mcolumn+2))+column);

					neigh.add(row +""+ (column-1));
					neigh.add((row+1) +""+column);
					neigh.add(row +""+ (column+1));
					neigh.add((row-1) +""+column);
					
					linkFields(t.getName(),neigh);
					neigh.clear();
				}
			}
		}
		
	}
	
	
	
	
	/**
	 * Létrehoz egy tile-t a paraméterek szerint, és azt hozzáadja a jégmező tábláihoz
	 * @param _name Tábla neve
	 * @param _type Tábla típusa
	 * @param _snow Táblán lévő hó mennyisége
	 */
	public void createField(String _name, String _type, int _snow) {
		Tile newT = null;
		switch(_type) {
			case "s":
				newT = new Stable();
				break;
			case "u":
				Random rand = new Random(); 
				newT = new Unstable(rand.nextInt(3)+2);
				break;
			case "h":
				newT = new Hole();
				break;
		}
		newT.snowLayer = _snow;
		newT.setName(_name);
		tiles.add(newT);
	}
	
	/**
	 * Létrehoz egy tile-t a paraméterek szerint, és azt hozzáadja a jégmező tábláihoz
	 * @param _name Tábla neve
	 * @param _type Tábla típusa
	 * @param _snow Táblán lévő hó mennyisége
	 */
	public void createField(String _name, String _type, int _snow, int _stab) {
		Tile newT = null;
		switch(_type) {
			case "s":
				newT = new Stable();
				break;
			case "u":
				newT = new Unstable(_stab);
				break;
			case "h":
				newT = new Hole();
				break;
		}
		

		newT.snowLayer = _snow;
		newT.setName(_name);
		tiles.add(newT);

	}
	
	/**
	 * A szomszédok megadása
	 */
	public void linkFields(String _name, List<String> _neighbors) {
		Tile t = getTileByName(_name);
		if(t != null) {
			for(int i = 0; i < _neighbors.size();i++) {
				
				t.addNeighbor(getTileByName( _neighbors.get(i)));

			}
			
		}
	}

	
	/**
	 * A szomsz�dok helyess�g�nek tesztel�s�re szolg�l� met�dus
	 * 
	 *  @param index A vizsg�land� t�bl�nak az indexe.
	 */
	public void printN(int index) {
		Tile t = tiles.get(index);
		
		List<Tile> tArray = t.getNeighbors();
		
		for(Tile ti : tArray) {
			if(ti != null)
				System.out.println(tiles.indexOf(ti));
		}
	}
	
	/**
	 * Visszaad egy a mez�b�l random v�lasztott t�bl�t,
	 * a vihar epicenter�nek meghat�roz�s�hoz kell.
	 * 
	 * @return random j�gt�bla
	 */
	public static Tile getRandomTile() {
		return tiles.get(new Random().nextInt(tiles.size()));
	}
	
	/**
	 * Visszaadja a jégmezőből a paraméterrel egyező nevű tile-t. Ha nincs ilyen nevű tile akkor null-t ad vissza
	 * 
	 *  @return A névvel azonos tile a tiles listából
	 */
	public static Tile getTileByName(String _name) {
		for(Tile t : tiles) {
			if(t.getName().equals(_name))
				return t;
		}
		return null;
	}

}