class JavaApplication {
	public static void execution(){
		
		Department department = new Department(1, "Btech");

		department.displayDepartmentInfo();

		Student student = new Student(12, "Raja", "raja@gmail.com", 9876543210l);

		department.createStudent(student);

		department.getStudent().displayStudentInfo();

		Project project = new Project(1, "E-Commerce", "Java based web application");

		department.getStudent().createProject(project);

		department.getStudent().getProject().displayProjectInfo();




	}
}