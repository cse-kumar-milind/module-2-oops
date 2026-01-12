public class Department {
	private int id;
	private String name;

	private Student student;

	public Department(){

	}
	public Department(int id, String name){
		this.id = id;
		this.name = name;
	}

	public int getId(){
		return id;
	}
	public void setId(int id){
		this.id = id;
	}

	public String getName(){
		return name;
	}
	public void setName(String name){
		this.name = name;
	}

	public Student getStudent(){
		return student;

	}
	public void setStudent(Student student) {
		this.student = student;
	}

	public void displayDepartmentInfo(){
		System.out.println("Department Info");
		System.out.println("---------------");
		System.out.println("Id : "+getId());
		System.out.println("Name : "+getName());
		System.out.println();

	}

	public void createStudent(Student student){
		if(this.getStudent() == null && student != null){
			this.setStudent(student);
			System.out.println("Student Created!\n");
		}
		else {
			System.out.println("Student Not Created!\n");
		}
	}

	public void readStudent(){
		if(this.getStudent() != null){
			this.getStudent().displayStudentInfo();
			System.out.println("Student Displayed!\n");
		}
		else {
			System.out.println("Student Cannot Be Displayed!\n");
		}
	}

	public void updateStudent(int id, String mailId, long contactNumber) {
		if (id > 0 && mailId != null && contactNumber != 0){
			if( this.getStudent().getId() == id){
				this.getStudent().setMailId(mailId);
				this.getStudent().setContactNumber(contactNumber);
				System.out.println("Student Details Updated!\n");
			}
			else {
				System.out.println("Student Details Not Updated!\n");

			}
		}
		else {
			System.out.println("Invalid Data!\n");
		}
	}

	public void deleteStudent(int id){
		if (id > 0){
			if(this.getStudent().getId() == id){
				this.setStudent(null);
				System.out.println("Student Deleted!\n");
			}
			else {
				System.out.println("Student Not Deleted!\n");
			}
		}
		else {
			System.out.println("Invalid Data!\n");
		}
	}
}