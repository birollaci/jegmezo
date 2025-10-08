package jegmezo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Scanner;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/** Azokat a jï¿½tï¿½kosokat reprezentï¿½lja, akit az Kutatï¿½ osztï¿½lyba tartoznak.*/
public class Researcher extends Player implements ResearcherAbility {
	 static JFrame frame = new JFrame("Jï¿½gmezï¿½");
	 
	/**
	 *A Kutatï¿½ osztï¿½ly konstruktora. 
	 *  
	 *  @param g a game, amelynek a jï¿½tï¿½kos rï¿½sze.
	 *  @param t a Tile amelyen a jï¿½tï¿½kos ï¿½ll.
	 *  @param n a Jï¿½tï¿½kos kezdï¿½ hï¿½Pontjai.
	 */
	Researcher(String name, Game g,Tile t) {
		super(name,g, t);
		this.setHeatPoint(4);
	}
	
	/** Megmondja mi tï¿½rtï¿½nik a kutatï¿½val, ha hï¿½viharba kerï¿½l */
	@Override
	public boolean hitByBlizzard() {
		this.removeHeatPoint(1);
		return true;
	}
	
	/**
	 *A kutatï¿½ sajï¿½t kï¿½pessï¿½ge melynek segitsï¿½gï¿½vel megvizsgï¿½lja a szomszï¿½dos tile stabilitï¿½sï¿½t.
	 *
	 *@param watchTile  a tile amit megvizsgï¿½l.
	 *@return a hï¿½ szintje.
	 */
	@Override
	public void rAbility(Tile t) {
		int stab = t.getStabilityCount();
		System.out.println("tileStability: " + stab);
	}

	/** Megmondja hogy mi tï¿½rtï¿½nik a kutatï¿½val, ha vizbe esik*/
	@Override
	public void fallIntoWater() {
		this.inWater = true;
		
	}
	
	/**
	 * Ez tï¿½rtï¿½nik akkor, amikor a kutatï¿½t megprï¿½bï¿½ljï¿½k megmenteni.
	 * 
	 * @param tile a tile amin a megmentï¿½ ï¿½ll.
	 */
	@Override
	public void rescue(Tile tile) {
		this.tileUnderLivingThings.decreaseNumberOfPlayersOnTile();
		this.tileUnderLivingThings.remove(this);
		this.inWater = false;
		tile.accept(this);
		tile.increaseNumberOfPlayersOnTile();
		this.tileUnderLivingThings = tile;
	}

	@Override
	public boolean hitByPolarBear() {
		g.gameOver();
		return false;
	}
	/**A researcher kepesege */
	@Override
	public void useAbility() {
	   	frame = new JFrame("Ability");
	   	
	   	JButton up = new JButton("UP");
	   	up.setBounds(120, 10, 100, 50);
	   	up.addActionListener(new ActionListener(){  
	   		public void actionPerformed(ActionEvent e){  
	            int i = 1;
	   			work(i);
	        }  
	    });  
	   	JButton down = new JButton("DOWN");
	   	down.setBounds(120, 70, 100, 50);
	   	down.addActionListener(new ActionListener(){  
	   		public void actionPerformed(ActionEvent e){  
	            int i = 3; 
	            work(i);
	        }  
	    });
	   	JButton right = new JButton("RIGHT");
	   	right.setBounds(230, 70, 100, 50);
	   	right.addActionListener(new ActionListener(){  
	   		public void actionPerformed(ActionEvent e){  
	            int i = 2; 
	            work(i);
	        }  
	    });
	   	JButton left = new JButton("LEFT");
	   	left.setBounds(10, 70, 100, 50);
	   	left.addActionListener(new ActionListener(){  
	   		public void actionPerformed(ActionEvent e){  
	            int i = 4; 
	            work(i);
	        }  
	    });
 		frame.add(up);
 		frame.add(down);
 		frame.add(right);
 		frame.add(left);
 		frame.setBounds(100, 100, 360, 180);
 		frame.setLayout(null);  
 		frame.setVisible(true);
	}
	
	/**a gombok mûködését segíti*/
	public void work(int i) { 
        i = tileUnderLivingThings.getNeighbor(i-1).getStabilityCount();
 		if(i == -1) {
 			Game.sidepanelUpdate("Stabil");
 		}else {
 			if(i == 0) {
 				Game.sidepanelUpdate("Hole");
 			}else {
 				Game.sidepanelUpdate("Instabil: "+i);
 			}
 		}
	}

	@Override
	public void whatToDraw(Grap g) {
		boolean b = false;
		if(Game.getCurrentPlayer().equals(this))
			b = true;
		g.drawResearcher(b);
	}
}