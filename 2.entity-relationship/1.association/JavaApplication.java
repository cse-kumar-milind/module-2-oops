class JavaApplication {
	public static void execution() {

		Engine engine = new Engine(1515.85, 5, 10); //Composition
		MediaPlayer mediaPlayer = new MediaPlayer("Sony", "India", 8099.99); //Aggregation

		//Dependency Injection - Constructor
		Car car = new Car("Hyundai-Creta","White","India",969696.6969,engine); 
		car.displayCarDetails();
		car.getEngine().displayEngineDetails();

		//Dependency Injection - Setter Method
		car.setMediaPlayer(mediaPlayer);
		car.getMediaPlayer().displayMediaPlayerDetails();




	}
}