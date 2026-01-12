class SoftwareTrainer extends Employee {
	String designation;
	double salary;
	String role;
	double incentive;
	static String department;
	static String branch;
	static String company;

	static{
		department = "Software Trainer";
		branch = "Jalandhar";
		comapny = "Test Yantra";
		city = "Jalandhar";
		state = "Punjab";
		country = "India";
	}

	public void task(){
		System.out.println("Training the Trainees");
	}
	public void reverseKT(){
		System.out.println("Explanation about latest Software Development and testing tools and technologies");
	}

	public void displaySoftwareTrainerInfo() {
		System.out.println("Software ");
	}

}