
public class Vehicle {
	private String brand;
	private int year;

	public void start() {
		System.out.println("Vehicle started.");
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public static void printVehicleInfo(Vehicle vehicle) {
		System.out.println("brand: " + vehicle.getBrand() + ", year: " + vehicle.getYear());
		vehicle.start();
	}
}
