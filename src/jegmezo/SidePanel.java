package jegmezo;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

public class SidePanel extends JPanel implements ActionListener{

	/**
     * A bal oldali panel háttere
     */
	private Image img1;
	
	/**
     * A középső oldali panel háttere
     */
	private Image img2;
	
	/**
     * A jobb oldali panel háttere
     */
	private Image img3;
	
	Game game;
	Player player;
    
	/**
	 * A bal oldali panel infói
	 */
	JTextArea Info = new JTextArea("Name: \nWorkpoint: \nHeatPoint: \nGunPart collected: ");
	
	/**
	 *  A középső panelen lévő label
	 */
	JLabel Message = new JLabel("", SwingConstants.CENTER);
	
	/**
     * A player nevét megjelenítő label
     * A bal oldali panelhez fontos
     */
	JLabel l1 = new JLabel("");
	
	/**
     * A player workPointját megjelenítő label
     * A bal oldali panelhez fontos
     */
    JLabel l2 = new JLabel("");
    
    /**
     * A player heatPontját megjelenítő label
     * A bal oldali panelhez fontos
     */
    JLabel l3 = new JLabel("");
    
    /**
     * A gunPartok számát megjelenítő label
     * A bal oldali panelhez fontos
     */
    JLabel l4 = new JLabel("");

    /**
     * Felfelé gomb
     * A jobb oldali panelhez fontos
     */
    JButton b_up = new JButton("UP");
    
    /**
     * Jobbra gomb
     * A jobb oldali panelhez fontos
     */
    JButton b_right = new JButton("RIGHT");
    
    /**
     * Lefelé gomb
     * A jobb oldali panelhez fontos
     */
    JButton b_down = new JButton("DOWN");
    
    /**
     * Balra gomb
     * A jobb oldali panelhez fontos
     */
    JButton b_left = new JButton("LEFT");
	
    
    /**
     * Sidepanel konstruktor
     * @param i a sidepanel megkülönböztető száma
     * @param g a game
     */
	SidePanel(int i, Game g){
		game = g;
		player = game.getCurrentPlayer();
		Font fFont = new Font("Times New Roman", Font.BOLD, 15);
		Dimension size;
		switch(i){
			case 1:	img1 =new ImageIcon("Background3_1.jpg").getImage();
					size = new Dimension(img1.getWidth(null), img1.getHeight(null));
				    setPreferredSize(size);
				    setMinimumSize(size);
				    setMaximumSize(size);
				    setSize(size);
				    setBorder(null);
				    setLayout(null);
				    
			        Info.setFont(fFont);
			        Info.setLocation(50,75);
			        Info.setSize(100,100);
			        Info.setEditable(false);
			        Info.setBorder(null);
			        Info.setBackground(new Color(0, 0, 0, 0));
			        Info.getCaret().deinstall( Info );
			        add(Info);
			        
			        
			        
			        l1.setFont(fFont);
			        l1.setLocation(180,75);
			        l1.setSize(75,25);
			        l1.setBorder(null);
			        l1.setBackground(new Color(0, 0, 0, 0));
			        add(l1);
			        
			        l2.setFont(fFont);
			        l2.setLocation(180,92);
			        l2.setSize(75,25);
			        l2.setBorder(null);
			        l2.setBackground(new Color(0, 0, 0, 0));
			        add(l2);
			        l3.setFont(fFont);
			        l3.setLocation(180,109);
			        l3.setSize(75,25);
			        l3.setBorder(null);
			        l3.setBackground(new Color(0, 0, 0, 0));
			        add(l3);
			        
			        l4.setFont(fFont);
			        l4.setLocation(180,126);
			        l4.setSize(75,25);
			        l4.setBorder(null);
			        l4.setBackground(new Color(0, 0, 0, 0));
			        add(l4);
			        
				break;
			case 2:	img2 =new ImageIcon("Background3_2.jpg").getImage();
					size = new Dimension(img2.getWidth(null), img2.getHeight(null));
				    setPreferredSize(size);
				    setMinimumSize(size);
				    setMaximumSize(size);
				    setSize(size);
				    setLayout(null);
				    
			        Message.setFont(fFont);
			        Message.setLocation(70,65);
			        Message.setSize(200,100);
			        Message.setBorder(null);
			        Message.setBackground(new Color(0, 0, 0, 0));
			        add(Message);
				break;
			case 3:	img3 =new ImageIcon("Background3_3.jpg").getImage();
					size = new Dimension(img3.getWidth(null), img3.getHeight(null));
				    setPreferredSize(size);
				    setMinimumSize(size);
				    setMaximumSize(size);
				    setSize(size);
				    setLayout(null);
				    
				    b_up.addActionListener(this);
				    b_right.addActionListener(this);
				    b_down.addActionListener(this);
				    b_left.addActionListener(this);
			        
			        b_up.setSize(70,50);
			        b_up.setFont(fFont);
			        b_up.setLocation(135,65);
			        b_up.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
			        b_up.setContentAreaFilled(false);
			        add(b_up);
			        b_right.setSize(70,50);
			        b_right.setFont(fFont);
			        b_right.setLocation(200,110);
			        b_right.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
			        b_right.setContentAreaFilled(false);
			        add(b_right);
			        b_down.setSize(70,50);
			        b_down.setFont(fFont);
			        b_down.setLocation(135,110);
			        b_down.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
			        b_down.setContentAreaFilled(false);
			        add(b_down);
			        b_left.setSize(70,50);
			        b_left.setFont(fFont);
			        b_left.setLocation(70,110);
			        b_left.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
			        b_left.setContentAreaFilled(false);
			        add(b_left);
				break;
			default: System.out.println("Ilyen panel nincs!");
				break;
		}
	}
	
	/**
	 * A sidepanelen belüli gombnyomások kezeléséért felelős metódus
	 */
	public void actionPerformed(ActionEvent e) {
		player = game.getCurrentPlayer();	
		if(player.inWater== true)
			return;	
		if(e.getSource() == b_up) {
			player.move(1);
		}
		if(e.getSource() == b_left) {
			player.move(4);
		}
		if(e.getSource() == b_right) {
			player.move(2);
		}
		if(e.getSource() == b_down) {
			player.move(3);
		}
		if(player.inWater== true)
			player.setWorkPoint(1);
		player.reduceWorkPoint(1);
		
		game.sidepanelUpdate();
		if(player.workPoints == 0) {
			game.setNextPlayer();
			player = game.getCurrentPlayer();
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
	 * Az összes alsó panelt kirajzoló metódus
	 */
	public void paintComponent(Graphics g) {
		
	    g.drawImage(img1, 0, 0, null);
	    g.drawImage(img2, 0, 0, null);
	    g.drawImage(img3, 0, 0, null);
	  }
	
	/**
	 * A bal oldali player status panelnek a setter metódusa
	 * @param s1 a megváltozott player név
	 * @param s2 a megváltozott workPointja
	 * @param s3 a megváltozott heatPointja
	 * @param s4 a megváltozott gunPart mennyisége
	 */
	public void writePanel(String s1, int s2, int s3, int s4) {
		l1.setText(s1);
		l2.setText(s2+"");
		l3.setText(s3+"");
		l4.setText(s4+"");
	}

	/**
	 * A középső panelen lévő label settere
	 * @param s a megváltozott szöveg
	 */
	public void writePanel(String s) {
		Message.setText(s);
	}

}
