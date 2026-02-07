package C3_ShapeDrawing;

public class Circle extends Shape{
	
	private int radius;
	
	public Circle(int radius) {
		super();
		this.radius = radius;
	}
	
	public void displayCircleOnly()
	{
		System.out.println("circle only");
	}
	@Override
	public void draw()
	{
		System.out.println("Circle Drawing");
		
	}
	public void displayInfo()
	{
		System.out.println("CIRCLE");
		
	}
	
	@Override
	public void calculateArea()
	{
		System.out.println("circle Area :"+radius*3);
		
		
	}
	

}

