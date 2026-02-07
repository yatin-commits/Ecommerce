package C3_ShapeDrawing;

import java.util.ArrayList;
import java.util.List;

public class Main {
	
	List<Shape> shapes = new ArrayList<>();
	public static void main(String[] args) {
		
		Main m = new Main();
		
		Shape sh = new Circle(5);
		Shape rect = new Rectangle(5,6);
		
		sh.displayInfo();
		sh.calculateArea();
		rect.calculateArea();
		rect.draw();
		

		
		Circle c = (Circle)sh;
		
		c.displayCircleOnly();
		
	}

}
