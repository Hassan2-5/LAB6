public class Plot{
	String id;
	Availbility avail;
	PlotType type;
	float price;
	PlotShape shape;
	float area;

	public Plot(String id, Availbility avail, PlotType type, float price, PlotShape shape){

		this.id = id;
		this.type = type;
		this.avail = avail;
		this.price = price;
		this.shape = shape;
		


	}
	
	public void calArea(int length, int height){
		if(shape.equals(PlotShape.RECTANGULAR))
			area = length*height;
		else
			area = 1/2*(length*height)
		
	}

// for Trapezium shape
	public void calArea(float front, float back, int depth){
		area = ((front + back) ÷ 2) × depth;

	}
//For L shape plot  
	public void calArea(float w1, float d1, float w2, float d2){
		area = (w1 × d1) + (w2 × d2)

	}







	public String toString(){
		return String.format("%s %s %.2f %s %s %.2f",id,type,price,avail,shape,area);


	}






}