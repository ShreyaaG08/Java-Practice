package polymorphism29_12_2026_geoshape;

import java.util.Scanner;

public class GeoShapeMain {

    public static void main(String[] args) {
    	    Scanner sc=new Scanner(System.in);

        GeoShape g;

        System.out.println("----- CIRCLE -----");

        g = new Circle();
        g.accept(sc);
        g.display();

        System.out.println("----- SQUARE -----");

        g = new Square();
        g.accept(sc);
        g.display();

        System.out.println("----- RECTANGLE -----");

        g = new Rectangle();
        g.accept(sc);
        g.display();

        System.out.println("----- TRIANGLE -----");

        g = new Triangle();
        g.accept(sc);
        g.display();
        
        sc.close();
    }
}
