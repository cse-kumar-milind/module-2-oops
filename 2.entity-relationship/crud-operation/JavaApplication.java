class JavaApplication {
	public static void execution(){

		Student student = new Student(1, "Rani","rani@gmail.com",9998887776l);

		student.displayStudentInfo();

		Project project = new Project(1, "E-Commerce", "Java based web application");

		//Student will create a Project
		student.createProject(project);

		//Student will read the Project
		student.readProject();

		//Student will update the Project
		student.updateProject(1, "Reservation System", "Javascript based web application");

		student.readProject();

		//Student will delete the Project
		student.deleteProject(1);


	}
}