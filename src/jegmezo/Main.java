package jegmezo;

import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import javax.swing.JFrame;
import javax.swing.JOptionPane;



public class Main{
    //public static boolean test=false;
    public static List<String[] > lines=new ArrayList<String[]>();
    public static List<Player> players;
    public static List<Tile> tiles;
    static JFrame frame = new JFrame("Jï¿½gmezï¿½");
    static Field f = new Field();
    static Game g = new Game(f);
    static View view;
    
    //public static List<LivingThings> living=new ArrayList<>();
    public static void main(String[] args) {
    	init();
    	view = new View(g);
    	view.getMap().update();
    	g.sidepanelUpdate();
    	
    }
    
 
    /**Újra rajzolja a megadot Tilet a koordináták alapján
     * @param currentRow sor
     * @param currentColumn oszlop
     * */
    public static void redrawTile(int currentRow, int currentColumn) {
    	Tile t = g.getField().getTileByName(currentRow + "" + currentColumn);
		t.whatToDraw(view.getMap());
	}
    
   /**Egy fieldre lerak egy itemet
    * @param i az item amit lereak
    * @param f ebbõl egy random tilera rakja
    * */
   public static void placeItem(Item i, Field f ) {
	   Random rand = new Random();
	   boolean b = true;
       while(b) {
    	   String name = (rand.nextInt(f.Mrow)+1) +""+(rand.nextInt(f.Mcolumn)+1);
	       
	       if(f.getTileByName(name)!=null) {
	        	if(f.getTileByName(name).canPlace()){
	        		if(f.getTileByName(name).frozenItem == null){
		        	f.getTileByName(name).frozenItem = i;
		        	b = false;
	        		}
	        	}
	        }
       }
	}
   /**Elhelyez egy játékost a pályán
    * @param c tipus
    * @param pName a játékos neve
    * @param f a pálya ahol létre lesz hozva
    * @param g a játék, amelyben van
    * */
   public static void placePlayer(char c,String pName, Field f, Game g ) {
	   Random rand = new Random(); 
  	   boolean b = true;
       while(b) {
	        String name = (rand.nextInt(f.Mrow)+1) +""+(rand.nextInt(f.Mcolumn)+1);
	       
	        if(f.getTileByName(name)!=null) {
	        	if(f.getTileByName(name).getStabilityCount() == -1 || f.getTileByName(name).getStabilityCount() >0 &&  f.getTileByName(name).currentLivingThingsOnTile < f.getTileByName(name).getStabilityCount()){
		        	if(c == 'r')
		        		g.addPlayer(new Researcher(pName,g, f.getTileByName(name)));
		        	else
		        		g.addPlayer(new Eskimo(pName,g, f.getTileByName(name)));
		        	b = false;
	        	}
	        }
       }
	}			
   
   /**Elhelyez egy medvét a pályán
    * @param f a pálya ahol létre lesz hozva
    * @param g a játék, amelyben van
    * */
   public static void placePolarBear(Field f, Game g ) {
	   Random rand = new Random(); 
  	   boolean b = true;
       while(b) {
	        String name = (rand.nextInt(f.Mrow)+1) +""+(rand.nextInt(f.Mcolumn)+1);
	       
	        if(f.getTileByName(name)!=null) {
	        	if(f.getTileByName(name).getStabilityCount() != 0 && f.getTileByName(name).currentLivingThingsOnTile ==0){
	        		g.addPolarBear(new PolarBear(Field.getTileByName(name)));
	        		b = false;
	        	}
	        }
       }
	}		
   
   
   /**Megtudod adni hány játékos lesz
    * @param s a neve
    * */
   public static int dialog(String s) {
 		 int i = 0;
 		 boolean notSet = true;
 		 while(notSet) {
	   		try {
	   		 i = Integer.parseInt(JOptionPane.showInputDialog(
	  		        frame, 
	  		        s, 
	  		        "Input", 
	  		        JOptionPane.WARNING_MESSAGE
	  		    ));
	   		 	notSet = false;
	   		 	
	   		}
	   		catch(Exception e) {
	   		  i = 0;
	   		}
 		 }
 		 return i;
 		}
   
   /**Endgame*/
   public static void dialogExit(String s) {
	   JOptionPane.showMessageDialog(new JFrame(), s, s, JOptionPane.ERROR_MESSAGE);
		Main.view.dispatchEvent(new WindowEvent(Main.view, WindowEvent.WINDOW_CLOSING));
	}
 		
   /**A játék belsejének az inicializálása*/
 	public static void init() {
 			int numEsk = 0;
 			int numRes = 0;
 			while(numEsk+numRes < 3) {
	   			numEsk = dialog("Mennyi eskimo legyen:");
	   	    	numRes = dialog("Mennyi kutato legyen:");
 			}
 	    	for(int e = 0; e < numEsk; e++)
 	    		placePlayer('e',"e"+e, f, g);
 	    	for(int r = 0; r < numRes; r++)
 	    		placePlayer('r',"r"+r, f, g);
 	    	placePolarBear(f, g);
 	    	g.createBlizzard(new Blizzard());
 	    	
 	    	
 	    	placeItem(new GunParts(),f);
 	    	placeItem(new GunParts(),f);
 	    	placeItem(new GunParts(),f);
 	    	placeItem(new Rope(),f);
 	    	placeItem(new Rope(),f);
 	    	placeItem(new Rope(),f);
 	    	placeItem(new Rope(),f);
 	    	placeItem(new Shovel(),f);
 	    	placeItem(new Shovel(),f);
 	    	placeItem(new Shovel(),f);
 	    	placeItem(new Shovel(),f);
 	    	placeItem(new FragileShovel(),f);
 	    	placeItem(new FragileShovel(),f);
 	    	placeItem(new TentKit(),f);
 	    	placeItem(new TentKit(),f);
 	    	placeItem(new TentKit(),f);
 	    	placeItem(new TentKit(),f);
 	    	placeItem(new Food(),f);
 	    	placeItem(new Food(),f);
 	    	placeItem(new Food(),f);
 	    	placeItem(new DivingSuite(),f);
 	    	placeItem(new DivingSuite(),f);
 	    	placeItem(new DivingSuite(),f);
 	    	
 	}
}






