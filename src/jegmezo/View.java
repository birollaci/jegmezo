package jegmezo;

import java.awt.BorderLayout;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.util.*;
import javax.swing.*;

public class View extends JFrame implements KeyListener {

	/***
	 * pálya
	 */
	Grap map;
	/***
	 * alsó panelek
	 */
	Collection<SidePanel> sidePanels;
	/***
	 * Képkezelés
	 */
    static BufferedImage image;
    /***
	 * itt van a map
	 */
    static JPanel panelWest;
    Game game;
	Player player;
    SidePanel sidePanel1;
    SidePanel sidePanel2;
    SidePanel sidePanel3;
    
    /***
	 * Konstruktor osztály
	 */
	View( Game g){
		game = g;
		player = game.getCurrentPlayer();
		sidePanel1 = new SidePanel(1, g);
	    sidePanel2 = new SidePanel(2, g);
	    sidePanel3 = new SidePanel(3, g);
	    
        ImagePanel panel = new ImagePanel();
        /***
    	 * BorderLayoutot használunk
    	 */
        panel.setLayout(new BorderLayout());
        panel.setBorder( BorderFactory.createEmptyBorder(10,10,10,10) );
        
        
        //West panel;
        map = new Grap(7,11);
        panel.add(map, BorderLayout.CENTER);
   
        //East panel;      
        ActionPanel action = new ActionPanel(game); 
        action.setBorder( BorderFactory.createEmptyBorder(500,180,0,0) );
        panel.add(action, BorderLayout.EAST);

        //South panel;
        JPanel southPanel = new JPanel();  
        southPanel.setBorder( BorderFactory.createEmptyBorder(179,960,0,0) );
        panel.add(southPanel, BorderLayout.SOUTH);
        
        GroupLayout layout = new GroupLayout(southPanel);
        southPanel.setLayout(layout);
        
        /***
    	 * Alsó panelek elhelyezése
    	 */
        southPanel.add(sidePanel1);
        southPanel.add(sidePanel2);
        sidePanel2.setLocation(300, 0);
        southPanel.add(sidePanel3);
        sidePanel3.setLocation(650, 0);
        
        add(panel);
        getContentPane().add(panel);
        setResizable(false);
        pack();
        addKeyListener(this);
		setFocusable(true); //Szükséges a lenyomott billentyű figyeléséhez
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        
	}
	/***
	 * Visszatéríti az aktuális pályát
	 */
	public Grap getMap() {
		
		return map;
	}

	/**
	 * Visszatéríti a kért SidePanelt
	 * @param i
	 */
	public SidePanel getSidePanel(int i) {
		if(i==1) return sidePanel1;
		else if(i==2) return sidePanel2;
		else if(i==3) return sidePanel3;
		else return null;
	}

	public void updateAll() {
		// TODO - implement View.updateAll
		throw new UnsupportedOperationException();
	}

	public ActionPanel getActionPanel() {
		// TODO - implement View.getActionPanel
		throw new UnsupportedOperationException();
	}
	
	/***
	 * gombnyomások lekezeléséhez egy segédfüggvény
	 */
	private void konzol (char s) {
		if(player.inWater== true)
			return;	
		if(s == (char)(KeyEvent.VK_W + 32) || s == (char)KeyEvent.VK_W) {
			player.move(1);
		}
		if(s == (char)(KeyEvent.VK_D + 32) || s == (char)KeyEvent.VK_D) {
			player.move(2);
		}
		if(s == (char)(KeyEvent.VK_A + 32) || s == (char)KeyEvent.VK_A) {
			player.move(4);
		}
		if(s == (char)(KeyEvent.VK_S + 32) || s == (char)KeyEvent.VK_S) {
			player.move(3);
		}
		if(player.inWater== true)
			player.setWorkPoint(1);
		player.reduceWorkPoint(1);
		
		game.sidepanelUpdate();
		if(player.workPoints == 0) {
			game.setNextPlayer();
			player = Game.getCurrentPlayer();
			Main.view.getMap().update();
		}
		Main.view.getMap().update();
		
			if(game.getCurrentPlayer().inWater == true)
			{
				
				if(game.getCurrentPlayer().isDrownProof != true) {
					game.gameOver();
					return;
				}
			}
	}
	
	/**
	 *Lekezeli a gombnyomásokat
	 */
	public void keyTyped(KeyEvent e) {
		player = game.getCurrentPlayer();
		char s = e.getKeyChar();
		konzol(s);
	}
	public void keyReleased(KeyEvent e)	{}
	public void keyPressed(KeyEvent e)	{}

}