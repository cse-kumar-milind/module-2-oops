import java.lang.Object;//compiler imports Object class
class Student extends Object{ // compiler extends current class to Object class
	String name;
	char gender;
	String mailId;
	String dob;
	long contactNumber;

	//Constructor Overloading
	Student(String name, char gender, String dob) {
		super();//compiler calls the Object class constructor using super() keyword
		this.name = name;
		this.gender = gender;
		this.dob = dob;
	}
	Student(String name, char gender, String dob, String mailId) {
		this(name, gender, dob); //constructor chaining
		this.mailId = mailId;
	}
	Student(String name, char gender, String dob, String mailId, long contactNumber) {
		this(name, gender, dob, mailId); //constructor chaining
		this.contactNumber = contactNumber;
	}

	public void displayStudentInfo() {
		System.out.println("Student Info");
		System.out.println("------------");
		System.out.println("Name : "+name);
		System.out.println("Gender : "+gender);
		System.out.println("DOB : "+dob);
		System.out.println("Mail Id : "+mailId);
		System.out.println("Contact Number : "+contactNumber);
		System.out.println();
	}
}