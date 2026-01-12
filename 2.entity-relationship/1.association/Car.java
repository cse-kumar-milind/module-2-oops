public class Car {

	private String brand;
	private String color;
	private String make;
	private double price;

	//Car HAS-A Engine
	private Engine engine; //composition
	Car(String brand, String color, String make, double price, Engine engine){
		this.brand = brand;
		this.color = color;
		this.make = make;
		this.price = price;
		this.engine = engine;
	}
	//Car HAS-A MediaPLayer
	private MediaPlayer mediaPlayer; //aggregation


	public String getBrand(){
		return brand;
	}

	public String getMake(){
		return make;
	}

	public double getPrice(){
		return price;
	}
	public void setPrice(double price){
		this.price = price;
	}

	public String getColor(){
		return make;
	}
	public void setColor(String make){
		this.make = make;
	}
	//READ ONLY
	public Engine getEngine(){
		return engine;
	}
	//READ ONLY
	public MediaPlayer getMediaPlayer(){
		return mediaPlayer;
	}
	//WRITE ONLY
	public void setMediaPlayer(MediaPlayer mediaPlayer){
		this.mediaPlayer= mediaPlayer;
	}

	public void displayCarDetails(){
		System.out.println("Car Details");
		System.out.println("-----------");
		System.out.println("Brand : "+getBrand());
		System.out.println("Color : "+getColor());
		System.out.println("Price : "+getPrice());
		System.out.println("Make : "+getMake());
		System.out.println();

	}

}