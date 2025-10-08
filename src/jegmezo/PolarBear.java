package jegmezo;
/**A jatekban talalhato jegesmedvet reprezentalo osztaly*/
public class PolarBear extends LivingThings {
	
	Tile previousTile = null;
	/**A medve konstruktora
	 * @param t a tile amin a medve all
	 */
	public PolarBear(Tile t) {
		tileUnderLivingThings = t;
		previousTile = tileUnderLivingThings;
		t.accept(this);
	}
	/**A medve mozgasaert feleleos fuggveny
	 * @param destination megmondja hogy melyik szomszedra lep
	 */
	@Override
	public boolean move(int destination) {
		destination--;
		if(inWater == true)
		    inWater = false;
		if(destination < 0)
			return false;
		if(tileUnderLivingThings.getNeighbor(destination) != null) 
		{	
			previousTile  = tileUnderLivingThings;
			
			tileUnderLivingThings.remove(this);
			tileUnderLivingThings.getNeighbor(destination).accept(this);
			tileUnderLivingThings = tileUnderLivingThings.getNeighbor(destination);
			if(tileUnderLivingThings.getBuilding() != null) 
			{
				if(tileUnderLivingThings.getBuilding().hitByPolarBear())
					tileUnderLivingThings.hitByPolarBear();
			} else {
				tileUnderLivingThings.hitByPolarBear();
			}
		} else 
		{
			tileUnderLivingThings.remove(this);
			previousTile.accept(this);
			tileUnderLivingThings = previousTile;
			if(tileUnderLivingThings.getBuilding() != null) 
			{
				if(tileUnderLivingThings.getBuilding().hitByPolarBear())
					tileUnderLivingThings.hitByPolarBear();
			} else {
				tileUnderLivingThings.hitByPolarBear();
			}
		}
		return true;
	}
	/**Vizbe esik*/
	@Override
	public void fallIntoWater() {
		inWater = true;
		
	}
	@Override
	public void rescue(Tile tile) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean hitByBlizzard() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean hitByPolarBear() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void whatToDraw(Grap g) {
		g.drawPolarBear();
	}

}
