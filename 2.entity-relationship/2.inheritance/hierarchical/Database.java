class Database {
	public String url;
	public String username;
	public String password;
	public void connection() {
		System.out.println("Database Connected!");
	}
	public void disconnection() {
		System.out.println("Database Disconnected!");
	}
}