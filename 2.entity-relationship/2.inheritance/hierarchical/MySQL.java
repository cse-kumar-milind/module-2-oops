class MySQL extends Database {
	public void displayMySQLDBInfo() {
		System.out.println("MySQL DB Info");
		System.out.println("--------------");
		System.out.println("URL : "+url);
		System.out.println("UserName : "+username);
		System.out.println("Password : "+password);
		System.out.println();
	}
	public void crudOperation(){
		System.out.println("System Generated Queries!");
	}
}