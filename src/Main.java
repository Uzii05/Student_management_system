import java.util.Scanner;
import service.StudentService;
import users.Admin;
import users.NormalUser;

public class Main {
	public static void main(String []args) {
		Scanner sc=new Scanner(System.in);
		StudentService service=new StudentService();
		int choice;
		do {
			System.out.println("\n****LOGIN MENU*****");
			System.out.println("1.Admin");
			System.out.println("2.User");
			System.out.println("3.Exit");
			
			choice=sc.nextInt();
			switch(choice) {
			case 1:Admin admin=new Admin("Uzma");
			admin.role();
			int adminChoice;
			do {
				System.out.println("\n---ADMIN---");
				System.out.println("1.Add Student");
				System.out.println("2.View Student");
				System.out.println("3.Update Student");
				System.out.println("4.Delete Student");
				System.out.println("5.Admin Logout");
				
				System.out.println("Enter the choice:");
				adminChoice=sc.nextInt();
				
				switch(adminChoice) {
				case 1: service.addStudent();
				break;
				
				case 2:service.viewStudents();
				break;
				
				case 3:service.updateStudent();
				break;
				
				case 4:service.deleteStudent();
				break;
				
				case 5:System.out.println("Admin Logout");
				break;
				
				default: System.out.println("Invalid choice");
				}
				
			}while(adminChoice!=5); 
				break;
			
			case 2: NormalUser user=new NormalUser("Guest");
			user.role();
			int userChoice;
			
			do {
				System.out.println("\n----User Menu---");
				System.out.println("1.View Student");
				System.out.println("2.Logout");
				System.out.println("Enter choice:");
				userChoice=sc.nextInt();
				switch(userChoice) {
				case 1:service.viewStudents();
				break;
				
				case 2:System.out.println("User Logout");
				break;
				
				default:System.out.println("Invalid choice");
				}
			}while(userChoice!=2);
			break;
			
			case 3:System.out.println("Thank you");
			
			}
			
		}while(choice!=3);{
			sc.close();
		}
	}

}
