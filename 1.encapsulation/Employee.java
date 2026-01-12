public class Employee{

	private int id;
	private String name;
	private String mailId;
	private long contactNumber;

	public Employee(int id, String name, String mailId, long contactNumber){
		this.id = id;
		this.name = name;
		this.mailId = mailId;
		this.contactNumber = contactNumber;
	}

	
	public int getId(){
		return id;
	}
	
	public String getName(){
		return name;
	}

	public void setMailId(String mailId){
		this.mailId = mailId;
	}
	public String getMailId(){
		return mailId;
	}

	public void setContactNumber(long contactNumber){
		this.contactNumber = contactNumber;
	}
	public long getContactNumber(){
		return contactNumber;
	}
}