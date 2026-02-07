package C3_ShapeDrawing;

public class Rectangle extends Shape{
	private int length;
	private int width;
	
	
	
	
	public Rectangle(int length, int width) {
		super();
		this.length = length;
		this.width = width;
	}

	@Override
	public void draw()
	{
		System.out.println("rectangle drawing");
	}
	
	public void displayInfo()
	{
		System.out.println("RECT");
		
	}
	
	@Override
	public void calculateArea()
	{
		System.out.println("L X B "+length * width );
	}
	

}
