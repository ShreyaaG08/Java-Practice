package polymorphism29_12_2026__animal;

import java.util.Scanner;

public class AnimalMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Dog
		Dog d = new Dog();
		d.acceptData(sc);
		d.showData();
		// Tiger
		Tiger t = new Tiger();
		t.acceptData(sc);
		t.showData();
		// Cow
		Cow c = new Cow();
		c.acceptData(sc);
		c.showData();

		sc.close();

	}

}
