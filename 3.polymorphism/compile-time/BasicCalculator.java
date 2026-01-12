class BasicCalculator {
	//static method overloading
	public static String addition(int i, int j) {
		return "Addition of "+i+", "+j+" is : "+(i + j);
	}
	public static String addition(int i, int j, int k) {
		return "Addition of "+i+", "+j+", "+k+" is : "+(i + j + k);
	}
	public static String addition(double i, double j) {
		return "Addition of "+i+", "+j+" is : "+(i + j);
	}
	public static String addition(double i, double j, double k) {
		return "Addition of "+i+", "+j+", "+k+" is : "+(i + j + k);
	}

}