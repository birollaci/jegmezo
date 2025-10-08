package jegmezo;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

class ImagePanel extends JPanel {
	  /**A kirajzolandó kép*/
	  private Image img;
	
	  /**Az imagPanel létrehozása*/
	  public ImagePanel() {
		  
	  }
	  /**Az imagPanel létrehozása megadott képpel
	   * @param img egy elõre megadot kép
	   * */
	  public ImagePanel(String img) {
	    this(new ImageIcon(img).getImage());
	  }
	  /**A kép részleteinek beálítása*/
	  public ImagePanel(Image img) {
	    this.img = img;
	    Dimension size = new Dimension(img.getWidth(null), img.getHeight(null));
	    setPreferredSize(size);
	    setMinimumSize(size);
	    setMaximumSize(size);
	    setSize(size);
	    setLayout(null);
	  }
	  /**A kép beálítása kivülrõl*/
	  public void setImage(Image _img) {
		  img = _img;
	  }
	  /**A kép kirajzolása*/
	  public void paintComponent(Graphics g) {
	    g.drawImage(img, 0, 0, null);
	  }
}