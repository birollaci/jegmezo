package jegmezo;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.GroupLayout;
import javax.swing.JPanel;

public class Grap extends JPanel {

	/**
	 *  A maximális sorok száma
	 */
	private int rowCount;
	
	/**
	 *  A maximális oszlopok száma
	 */
	private int columnCount;
	
	/**
	 *  A jelenlegi sor száma
	 */
	private int currentRow;
	
	/**
	 *  A jelenlegi oszlop száma
	 */
	private int currentColumn;
	
	/**
	 *  A kirajzolási buffer, ide rajzoluk ki a majd egy Tileként megjelenő grafikus egységet
	 *   ezt rakjuk mele a ImagePanelekbe
	 */
	private BufferedImage bf;
	
	/**
	 * A buffered imageből kreált graphics2D
	 */
	private Graphics2D g;
	
	/**
	 *  A map háttere
	 */
	ImagePanel background;
	
	/**
	 *  A fieldben lévő tileokat reprezentáló grafikus elemek
	 */
	List<ImagePanel> panel;
	
	/**
	 *  A háttér képe
	 */
	Image img;
	
	/**
	 *  A jegesmedve képe
	 */
	Image polarBear;
	
	
	/**
	 *  A havas mező képe
	 */
	Image snowyTile;
	
	
	/**
	 *  A hó nélküli mező képe
	 */
	Image nakedTile;
	
	
	/**
	 *  A hóvihar képe
	 */
	Image blizzard;
	
	
	/**
	 *  Az item mezőn lévő létét jelző kép
	 */
	Image item;
	
	
	/**
	 *  A sátor képe
	 */
	Image tent;
	
	
	/**
	 *  Az iglu képe
	 */
	Image iglu;
	
	
	/**
	 *  Az eskimo képe
	 */
	Image eskimo;
	
	
	/**
	 *  A kutató képe
	 */
	Image researcher;
	
	
	/**
	 *  Az aktív eszkimo képe
	 */
	Image activeeskimo;
	
	
	/**
	 *  Az aktiv kutato képe
	 */
	Image activeresearcher;
	
	/**
	 * Grap konstruktora, itt történi a képek és a panel ImagePaneleinek inicializálása
	 * @param rC max sorok száma
	 * @param cC max oszlopok száma
	 */
	Grap(int rC, int cC){
		rowCount = rC;
		columnCount = cC;
		try {
			img = ImageIO.read(new File("Background1.jpg"));
			snowyTile = ImageIO.read(new File("Grafikus\\PicturesNew\\TileSnowOn.png"));
			polarBear = ImageIO.read(new File("Grafikus\\PicturesNew\\polarbear.png"));
			nakedTile = ImageIO.read(new File("Grafikus\\PicturesNew\\TileSnowOff.png"));
			blizzard = ImageIO.read(new File("Grafikus\\PicturesNew\\blizzard.png"));
			item = ImageIO.read(new File("Grafikus\\PicturesNew\\item.png"));
			tent = ImageIO.read(new File("Grafikus\\PicturesNew\\tent.png"));
			iglu = ImageIO.read(new File("Grafikus\\PicturesNew\\igloo.png"));
			eskimo = ImageIO.read(new File("Grafikus\\PicturesNew\\eskimo.png"));
			researcher = ImageIO.read(new File("Grafikus\\PicturesNew\\researcher.png"));
			activeeskimo = ImageIO.read(new File("Grafikus\\PicturesNew\\active_eskimo.png"));
			activeresearcher = ImageIO.read(new File("Grafikus\\PicturesNew\\active_researcher.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//
		background = new ImagePanel(img);
		this.setLayout(new GroupLayout(this));
		panel = new ArrayList<ImagePanel>();
		
		//
		bf = new BufferedImage(62,62, BufferedImage.TYPE_INT_ARGB);
		g = bf.createGraphics();
		for(currentRow = 0; currentRow < columnCount; currentRow++) {
			for(currentColumn = 0; currentColumn < rowCount; currentColumn++) {
				ImagePanel pan = new ImagePanel(bf);
				pan.setSize(62, 62);
				pan.setLocation(10 + currentRow * 70, 10 + currentColumn * 70);
				panel.add(pan);
				background.add(pan);
			}
		}
		add(background);
		
	}

	/**
	 * A map updateeléséért felelős metódus
	 * itt rajzoljuk újra a megváltozott pályát
	 */
	public void update() {
		drawEskimo(true);
		for(currentRow = 0; currentRow < columnCount; currentRow++) {
			for(currentColumn = 0; currentColumn < rowCount; currentColumn++) {
				
				bf = new BufferedImage(62,62, BufferedImage.TYPE_INT_ARGB);
				g = bf.createGraphics();
				Main.redrawTile(currentRow, currentColumn);
				panel.get(rowCount * currentRow + currentColumn).setImage(bf);
				repaint();
			}
		}
	}

	/**
	 * Az eszkimo kirajzolásáért felelős metódus
	 * @param chosen a currentplayer statusát jelézi
	 */
	public void drawEskimo(boolean chosen) {
		if(chosen)
			g.drawImage(activeeskimo, 10, 25, 45, 60, 0, 0, 35, 35, null);
		else
			g.drawImage(eskimo, 10, 25, 45, 60, 0, 0, 35, 35, null);
	}

	/**
	 * Az kutató kirajzolásáért felelős metódus
	 * @param chosen a currentplayer statusát jelézi
	 */
	public void drawResearcher(boolean chosen) {
		if(chosen)
			g.drawImage(activeresearcher, 10, 25, 39, 59, 0, 0, 29, 34, null);
		else
			g.drawImage(researcher, 10, 25, 39, 59, 0, 0, 29, 34, null);
	}
	
	/**
	 * Kiírja a tilon levő játékosok számát
	 * @param count a kiírandó játékosszám
	 */
	public void drawPlayerCount(int count) {
		g.setColor(Color.BLACK);
		g.setFont(new Font("Serif", Font.BOLD, 14));
		String s = String.valueOf(count);
		g.drawString(s, 47, 55);
	}
	
	/**
	 * Kiírja a tilon levő hómennyiséget
	 * @param count homennyiseg
	 */
	public void drawSnowCount(int count) {
		g.setColor(Color.BLACK);
		g.setFont(new Font("Serif", Font.BOLD, 14));
		String s = String.valueOf(count);
		g.drawString(s, 27, 18);
	}

	/**
	 * A Hole-t reprezentáló grafikus elemet rajzolja ki
	 */
	public void drawHole() {}

	/**
	 * A havas tile-t reprezentáló grafikus elemet rajzolja ki
	 */
	public void drawSnowyTile() {
		g.drawImage(snowyTile, 0, 0, null);
	}

	/**
	 * A hó nélküli tile-t reprezentáló grafikus elemet rajzolja ki
	 */
	public void drawNakedTile() {
		g.drawImage(nakedTile, 0, 0, null);
	}

	/**
	 * A jegesmedvét reprezentáló grafikus elemet rajzolja ki
	 */
	public void drawPolarBear() {
		g.drawImage(polarBear, 8, 30, 65, 90, 0, 0, 62, 62, null);
	}

	/**
	 * A sátrat reprezentáló grafikus elemet rajzolja ki
	 */
	public void drawTent() {
		g.drawImage(tent, 5, 5, 26, 23, 0, 0, 21, 18, null);
	}
	
	/**
	 * Az iglut reprezentáló grafikus elemet rajzolja ki
	 */
	public void drawIglu() {
		g.drawImage(iglu, 5, 5, 27, 20, 0, 0, 22, 15, null);
	}

	/**
	 * A hóvihar jelenlétét reprezentáló grafikus elemet rajzolja ki
	 */
	public void drawBlizzard() {
		g.drawImage(blizzard, 40, 5, 59, 23, 0, 0, 19, 18, null);
	}

	/**
	 * Az item jelenlétét reprezentáló grafikus elemet rajzolja ki
	 */	
	public void drawItem() {
		g.drawImage(item, 5, 45, 8, 57, 0, 0, 3, 12, null);
	}
	
	/**
	 * Az egész újrarajzolásáért felelős metódus
	 */	
	public void repaint() {
		super.repaint();
	}
	
	/**
	 * A componensek újrarajzoplásáért felelős metódus
	 */	
	public void paintComponent(Graphics g) {
		
	    g.drawImage(img, 0, 0, null);
	    g.drawImage(snowyTile       , 0, 0, null);
		g.drawImage(polarBear       , 0, 0, null);
		g.drawImage(nakedTile       , 0, 0, null);
		g.drawImage(blizzard        , 0, 0, null);
		g.drawImage(item            , 0, 0, null);
		g.drawImage(tent            , 0, 0, null);
		g.drawImage(iglu            , 0, 0, null);
		g.drawImage(eskimo          , 0, 0, null);
		g.drawImage(researcher      , 0, 0, null);
		g.drawImage(activeeskimo    , 0, 0, null);
		g.drawImage(activeresearcher, 0, 0, null);
	  }

}