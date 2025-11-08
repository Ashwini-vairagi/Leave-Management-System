package com.Controller1;
import java.util.*;
import com.Server1.*;
import java.sql.SQLException;

class ADMIN
{
	ManagementServer1 ms=new ManagementServer1();
	
	Scanner sc=new Scanner(System.in);
	
	void admin()throws SQLException {
	

		System.out.println("Input User Name");
		String uN=sc.nextLine();
		System.out.println("Input User Password");
		String userpassword=sc.nextLine();
		boolean flag=ms.isvalidation(uN,userpassword);
		
		if(flag) {
			while(true) {
				try {  
	while(true) {
		System.out.println();
	System.out.println("Enter Choice");
	System.out.println("-'-'-'-'-'(1.)Add Employee'-'-'-'-'-");
	System.out.println("'-'-'-'-'-(2.)View Pending Requests'-'-'-'-'-");
	System.out.println("'-'-'-'-'-(3.)Search Leave Records'-'-'-'-'-");
	System.out.println("'-'-'-'-'-(4.)View Monthly Leave '-'-'-'-'-");
	System.out.println("'-'-'-'-'-(5.)Remove Employee-'-'-'-'-'");
	System.out.println("'-'-'-'-'-(6.)Log Out'-'-'-'-'-");
	System.out.println();
	int option=Integer.parseInt(sc.nextLine());
	
	switch(option) {
	
	case 1:

		ms.addEmployee();
		
	break;
	
	case 2:

			ms.getPendingLeaveList();
		break;
		
	case 3 :

		ms.searchByDate();
           		
           	break;
	case 4:
		ms.getLeaveDetail();
		break;
		
	case 5:

		ms.removeEmployee();
		
		break;
	case 6 :
		return;
		
		default :
			System.out.println("Invalid Choice");
			System.out.println();
	}
	
}
}

		catch(NumberFormatException e2) {
			System.out.println("Please Enter Valid Input");
			System.out.println();
		}
				System.out.println();
				System.out.println("Do You Want To Continue Yes/No");
				String conti=sc.nextLine();
				if(conti.equalsIgnoreCase("no")) {
					break;
				}
		}
		}
		else {
			System.out.println();
			System.out.println("++++ Wrong Password/User Name......Please Try Again++++");
			System.out.println();
		}
	}
}

class USER
		{

	ManageLeaveServer2 mls=new ManageLeaveServer2();
	Scanner sc=new Scanner(System.in);
	
	void user()throws SQLException {
		
	
		System.out.println("Input User Name");
		String uN1=sc.nextLine();
		System.out.println("Input User Password");
		String userpassword1=sc.nextLine();
	
		int flag1=mls.userValidation(uN1,userpassword1);
		
		if(flag1>0) {
			
			while(true) {
				try {

				while(true) {
					
					
			System.out.println("Enter Choice");
					System.out.println("'-'-'-'-'-(1.)Add Leave Request-'-'-'-'-'-");
					System.out.println("'-'-'-'-'-(2.)View Leave History-'-'-'-'-'-");
					System.out.println("'-'-'-'-'-(3.)View Monthly Leave-'-'-'-'-'- ");
					System.out.println("'-'-'-'-'-(4.)Create New Password-'-'-'-'-");
					System.out.println("'-'-'-'-'-(5.)Log Out'-'-'-'-'-");
					System.out.println();
					int option=Integer.parseInt(sc.nextLine());
					
					switch(option) {
					
					case 1:
							
						mls.addLeaveRequest();
					
					break;
					
					case 2 :
						
							mls.getHistoryLeaveList(flag1);
						
		                   		break;
		                   		
					case 3 :
							
						mls.getLeaveDetail(flag1);
								
						break;
						
					case 4 :
						
						mls.createPassword(flag1);
						
						break;
						
					case 5 :
						return;
						
						default :
							System.out.println("Invalid Choice");
							System.out.println();
							}

			}

		}

			catch(NumberFormatException e1) {
				System.out.println("Please Enter Integer");
				System.out.println();
			}
				System.out.println("Do Yo Want To Continue Yes/No");
				String yN=sc.nextLine();
				if(yN.equalsIgnoreCase("NO")) {
					break;
				}
		}
	}
					else {
						System.out.println();
						System.out.println("+++++Wrong Password/User Name......Please Try Again+++++");
						System.out.println();
					}
		
	}
}
public class ManagementController {

	public static void main(String[]args) throws SQLException{
		
		Scanner sc=new Scanner(System.in);
		
		while(true) {
		
	try {
		while(true) {
			System.out.println("''''''''''''Welcome'''''''''''");			
			System.out.println("---------(1.)Login As Admin---------");
			System.out.println("---------(2.)Login As Employee---------");
			
			
			int choice=Integer.parseInt(sc.nextLine());
			
			switch(choice) {
			
			case 1 :
				
				ADMIN obj1=new ADMIN();
				obj1.admin();
				
				break;
				
			case 2 :
				
				USER obj2=new USER();
				obj2.user();
				
				break;
				
				default :
					System.out.println();
					System.out.println("Invalid Choice");
					System.out.println();

			}
		}
	}
	catch(NumberFormatException e1) {
		System.out.println();
		System.out.println("Please Enter Valid Input");
		System.out.println();
	}
		}
	}
}
