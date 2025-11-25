import java.util.ArrayList;

public class Program {

	public static void main(String[] args) {
		ArrayList<Vehicle> list = new ArrayList<Vehicle>();

		Vehicle c1 = new Car();

		c1.setYear(2020);
		c1.setBrand("Toyota");

		
		Vehicle c2 = new Car();

		c2.setYear(2020);
		c2.setBrand("Toyota");

		

		Vehicle m1 = new Motorcycle();

		m1.setYear(2020);
		m1.setBrand("Yamaha");

		Vehicle v1 = new Vehicle();

		v1.setYear(2020);
		v1.setBrand("Bike");

		Vehicle b1 = new Bicycle();

		b1.setYear(2020);
		b1.setBrand("Trinx");

//		c1.start();
//		m1.start();
//		v1.start();

		list.add(c1);
		list.add(m1);
		list.add(v1);
		list.add(b1);
		list.add(c2);

//		for (int i = 0; i < list.size(); i++) {
//			list.get(i).start();
//		}

//		for (Vehicle v : list)
//			v.start();

		for (Vehicle v : list)
			Vehicle.printVehicleInfo(v);
	}

}
