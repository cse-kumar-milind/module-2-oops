public class College {
	private int id;
	private String name;
	private int numberOfDepartment;
	private String address;

	private Department department;

	public College(){

	}
	public College(int id, String name, int numberOfDepartment, String address){
		this.id = id;
		this.name = name;
		this.numberOfDepartment = numberOfDepartment;
		this.address = address;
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

	public int getNumberOfDepartment(){
		return numberOfDepartment;
	}
	public void setNumberOfDepartment(int numberOfDepartment){
		this.numberOfDepartment = numberOfDepartment;
	}

	public String getAddress(){
		return address;
	}
	public void setAddress(String address){
		this.address = address;
	}

	public Department getDepartment(){
		return department;
	}
	public void setDepartment(Department department){
		this.department = department;
	}

	public void displayCollegeInfo(){
		System.out.println("College Info");
		System.out.println("---------------");
		System.out.println("Id : "+getId());
		System.out.println("Name : "+getName());
		System.out.println("Number Of Department : "+getNumberOfDepartment());
		System.out.println("Address : "+getAddress());
		System.out.println();

	}

	public void createDepartment(Department department){
		if(this.getDepartment() == null && department != null){
			this.setDepartment(department);
			System.out.println("Department Created!\n");
		}
		else {
			System.out.println("Department Not Created!\n");
		}
	}
	public void readDepartment(){
		if(this.getDepartment() != null){
			this.getDepartment().displayDepartmentInfo();
			System.out.println("Department Displayed!\n");
		}
		else {
			System.out.println("Department Cannot Be Displayed!\n");
		}
	}
	public void updateDepartment(int id, String mailId, long contactNumber) {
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
}