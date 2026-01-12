import java.util.Scanner;
class JavaApplication {
	static Employee e;
	public static void execution(){

		Scanner sc = new Scanner(System.in);

		boolean condition = true;

		int c;

		do{
			System.out.println("Select your choice");
			System.out.println("------------------");
			System.out.println("1. Create");
			System.out.println("2. Read");
			System.out.println("3. Update");
			System.out.println("4. Delete");
			System.out.println("5. Exit");

			c = sc.nextInt();

			switch(c){
				case 1 : {
					System.out.println("Enter the Id : ");
					int id = sc.nextInt();
					System.out.println("Enter the Name : ");
					String name = sc.next();
					System.out.println("Enter the Mail Id : ");
					String mailId = sc.next();
					System.out.println("Enter the Contact Number : ");
					long contactNumber = sc.nextLong();

					e = new Employee(id, name, mailId, contactNumber);

					System.out.println("Employee Object Created!\n");

				}
				break;
				case 2 : {
					System.out.println(e.getId());
					System.out.println(e.getName());
					System.out.println(e.getMailId());
					System.out.println(e.getContactNumber());
					System.out.println();

				}
				break;
				case 3 : {
					System.out.println("Enter updated Mail Id : ");
					String mailId = sc.next();
					System.out.println("Enter updated Contact Number : ");
					long contactNumber = sc.nextLong();

					System.out.println("Employee Object Updated!\n");

				}
				break;
				case 4 : {

					e = null;
					System.out.println("Employee Object Deleted!\n");

				}
				break;
				case 5 : {
					condition = false;
					System.out.println("Thank you! Visit Again!\n");

				}
				break;
				default : {
					System.out.println("Invalid Choice! Please try again!\n");

				}

			}
		}while(condition);
	}
}