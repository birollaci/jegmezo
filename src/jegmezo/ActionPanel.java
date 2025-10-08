package jegmezo;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

public class ActionPanel extends JPanel implements ActionListener{

	private List<String> icons;
	private Image img;
	BufferedImage buttonIcon = null;
	BufferedImage buttonIcon1 = null;
	Player player;
	Game game;
	String kind;
	JButton button[] = new JButton[8];
	int itemc = 0;
	Item itemco[] = new Item[4];
	
	/**
	 * l�trehozza az oldals� gombokat �s funkci�t rendel hozz�sjuk
	 * @param g a j�t�k
	 */
	ActionPanel(Game g){
		game = g;
		player = g.getCurrentPlayer();
		img =new ImageIcon("Background2.jpg").getImage();
	    Dimension size = new Dimension(img.getWidth(null), img.getHeight(null));
	    setPreferredSize(size);
	    setMinimumSize(size);
	    setMaximumSize(size);
	    setSize(size);
	    setLayout(null);
	    icons = new ArrayList<>();
	    itemlist();
		try {
			buttonIcon = ImageIO.read(new File("Grafikus\\PicturesNew\\SkillKocka.png"));
		} catch (IOException ex) {
			// TODO Auto-generated catch block
			ex.printStackTrace();
		}
		itemc = 0;
		ImagePanel p;
		int help = 0;
		for(int i = 0; i < 8; i++) {
			button[i] = new JButton(new ImageIcon(buttonIcon));
			button[i].setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
			button[i].setContentAreaFilled(false);
			
			if(help < 4) {
				button[i].setBounds(18, (help +1)*50 + help*62, 66, 66);
				help += 4;
			}else {
				button[i].setBounds(98, (help-4 +1)*50 + (help-4)*62, 66, 66);
				help -= 3;
			}
			if(icons.size() > i) {
				p = new ImagePanel(new ImageIcon(icons.get(i)).getImage());
				button[i].add(p);
				itemc++;
			}
			button[i].addActionListener(this);
			add(button[i]);
		}
	}	
	
	/**
	 * A gombok funkci�ji�rt felel�s
	 */
	public void actionPerformed(ActionEvent e) {	
			player = game.getCurrentPlayer();
			Boolean use = false;
			if(e.getSource() == button[0]) {
				player.dig(1);
				use = true;
			}
			if(e.getSource() == button[1]) {
				player.useAbility();
				use = true;
			}
			if(e.getSource() == button[itemc-2]) {
				player.fireFlareGun();
				use = true;
			}
			if(e.getSource() == button[itemc-1]) {
				player.setWorkPoint(1);
				use = true;
			}
			if(itemc - 4 > 0 && !use) {
				if(e.getSource() == button[2]) {
					itemco[0].use(player);
				}
				if(e.getSource() == button[3]) {
					itemco[1].use(player);
				}if(e.getSource() == button[4]) {
					itemco[2].use(player);
				}
				if(e.getSource() == button[5]) {
					itemco[3].use(player);
				}
			}
			
			player.reduceWorkPoint(1);
			game.sidepanelUpdate();
			Main.view.getMap().update();
			drawSkills();
			if(player.workPoints == 0) {
				game.setNextPlayer();
				player = game.getCurrentPlayer();
				drawSkills();
				Main.view.getMap().update();
			}
			
			if(game.getCurrentPlayer().inWater == true)
			{
				
				if(game.getCurrentPlayer().isDrownProof != true)
					game.gameOver();
				return;
				
			}
			
			
	}
	
	/**
	 * A gombok �s a h�t�r kirajzol�s��rt felelel
	 */
	public void paintComponent(Graphics g) {
		
	    g.drawImage(img, 0, 0, null);
	  }
	/**
	 * Az icons list�t t�lti fel a megfelel� elemekkel
	 */
	public void itemlist() {
		icons.clear();
		icons.add("Grafikus\\PicturesNew\\handDig.png");
	    icons.add("Grafikus\\PicturesNew\\ability.png");
	    itemc = 0;
	    while(player.itemList.size() > itemc) {
	    	if(player.itemList.get(itemc).draw() == "Kotel") {
	    		icons.add("Grafikus\\PicturesNew\\Rope.png");
	    	}
	    	if(player.itemList.get(itemc).draw() == "Aso") {
	    		icons.add("Grafikus\\PicturesNew\\Shovel.png");
	    	}
	    	if(player.itemList.get(itemc).draw() == "Torekeny aso") {
	    		icons.add("Grafikus\\PicturesNew\\FragileShovel.png");
	    	} 
	    	if(player.itemList.get(itemc).draw() == "Sator"){
	    		icons.add("Grafikus\\PicturesNew\\tentkit.png");
	    	}
	    	itemco[itemc] =player.itemList.get(itemc);
	    	itemc++;
	    	
	    }
	    icons.add("Grafikus\\PicturesNew\\rocket.png");
	    icons.add("Grafikus\\PicturesNew\\nextRound.png");
	    
	}
	/**
	 * A gombokra r�rajzolja a megfelel� iconokat
	 */
	public void drawSkills() {
		ImagePanel p;
		for(int i = 0; i < 8; i++) {
			button[i].setVisible(false);
		}
		itemlist();
		int help = 0;
		for(int i = 0; i < 8; i++) {
			button[i] = new JButton(new ImageIcon(buttonIcon));
			button[i].setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
			button[i].setContentAreaFilled(false);
			
			if(help < 4) {
				button[i].setBounds(18, (help +1)*50 + help*62, 66, 66);
				help += 4;
			}else {
				button[i].setBounds(98, (help-4 +1)*50 + (help-4)*62, 66, 66);
				help -= 3;
			}
			button[i].addActionListener(this);
			add(button[i]);
		}
		itemc = 0;
		while(icons.size() > itemc) {
			p = new ImagePanel(new ImageIcon(icons.get(itemc)).getImage());
			button[itemc].add(p);
			itemc++;
		}
	}
}