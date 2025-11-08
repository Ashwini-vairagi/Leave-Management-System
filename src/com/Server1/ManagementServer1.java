package com.Server1;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import com.DAO1.ManagementDAO1;
import com.Model1.EmployeeModel1;
import com.Model1.LeaveEmployee1;
import com.Model1.LeaveRequest;
import java.util.*;

public class ManagementServer1 {
	
	Scanner sc=new Scanner (System.in);
	
	ManagementDAO1 dao=new ManagementDAO1();
	
	public boolean isvalidation(String userName,String password) throws SQLException {
		
		return dao.isvalidation(userName,password);
			}
	
	public void addEmployee() throws SQLException{
		
		while(true) {
			try {
				System.out.println();
		System.out.println("Enter Employee ID----");
		int id=Integer.parseInt(sc.nextLine());
		
		boolean flag=dao.isIdAvailable(id);
		if(!flag) { 
		System.out.println("Enter First Name----");
		String fName=sc.nextLine();
		System.out.println("Enter Last Name----");
		String lName=sc.nextLine();
		System.out.println("Enter Department----");// make sure (IT,MANAGER,SALES) i have improve
		String department=sc.nextLine();
		System.out.println("Enter User Name----");
		String userName=sc.nextLine();
		System.out.println("Enter Password....");// i have improve
		String password=sc.nextLine();
		
		EmployeeModel1 obj=new EmployeeModel1(id,fName,lName,department,userName,password); 
			dao.addEmployee(obj);
			System.out.println();
			System.out.println(".....Employee Added......");
			break;
			}
			else {
				
				System.out.println();
				System.out.println(".....ID Already Exist");
				System.out.println();
			}
			}
			catch(NumberFormatException e1) {
				System.out.println("Please Enter Valid Input");
				System.out.println();
			}
		}
		
	}
	public void getPendingLeaveList()throws SQLException{
		
		
	      List<LeaveEmployee1>list=dao.getPendingLeaveList();
	      
	      if(list.size()>0) {

				System.out.println();
			System.out.println("All the Pending List Here....");
			System.out.println();

	           for(LeaveEmployee1 e:list){
	        	   System.out.println();
	               System.out.println(e);
	               System.out.println();
	               updateStatus();
	           }
	      		}
	      else {
				System.out.println();
	   	   System.out.println("No Pending Record Found.");
			System.out.println();
	      }

	}
	
	public void updateStatus()throws SQLException {

			while(true) {
				try {
					System.out.println();
			System.out.println("Enter ID");
			int id1=Integer.parseInt(sc.nextLine());
			
			boolean flag=dao.isIdAvailable(id1);
			if(flag) {
			System.out.println("Enter Applied On Date");
			LocalDate appliedOn=LocalDate.parse(sc.nextLine());
			System.out.println("Approved/Rejected Leave");
			String status1=sc.nextLine();
			
			
			if(status1.equalsIgnoreCase("Approved")) {
				int x=dao.updateStatus(id1,status1,appliedOn);
				if(x>0) {
					System.out.println();
			System.out.println("-----Approved-----");
			System.out.println();
				}
				else {
					System.out.println();
					System.out.println("------No Date Found------");
					System.out.println();
				}
			break;
			}
			else if(status1.equalsIgnoreCase("Rejected")) {
				int x=dao.updateStatus(id1,status1,appliedOn);
				if(x>0) {
				System.out.println();
				System.out.println("Rejected");
				System.out.println();
				break;
				}
			else {
				System.out.println();
				System.out.println("-----No Date Found------");
				System.out.println();
				
				}
			}
			else {
				System.out.println();
				System.out.println("-----Invalid Choice------");
				System.out.println();
				
				}
			}
			else {
				System.out.println();
				System.out.println("-----No Record Found------");
				System.out.println();
				
			}
				}
				catch(NumberFormatException e2) {
					System.out.println();
					System.out.println("Please Enter Valid Input");
					System.out.println();
				}
				catch(DateTimeParseException e3) {
					System.out.println();
					System.out.println("Please Enter Valid Input In [YYYY-MM-DD] Format");
					System.out.println();
				}
				
			}
		}
	
	public void getLeaveDetail()throws SQLException {
		
		while(true) {
			try {
				System.out.println();
		System.out.println("Enter Id");
		int id2=Integer.parseInt(sc.nextLine());
		
		boolean flag=dao.isIdAvailable(id2);
		if(flag) { 
		int month=0;
		while(true) {
			System.out.println("Enter Month");
			 month=Integer.parseInt(sc.nextLine());
		if(month<=0 || month>12) {
		System.out.println();
		System.out.println("Invalid Month");
		System.out.println();	
		}
		else {
			break;
		}
		}
		System.out.println("Enter Year");
		int year=Integer.parseInt(sc.nextLine());
		int y=dao.getLeaveDetail(id2,month,year);
		
		if(y>0) {
			System.out.println();
		System.out.println("In This Month Your Total Leave= "+y);
		System.out.println();
			break;
		}
		else {
			System.out.println();
			System.out.println("Yoy Have Not Taken Any Leave");
			System.out.println();
			break;
		}
		
		}
		else {
			
			System.out.println();
			System.out.println(".....ID Not Exist");
			System.out.println();
			
		}
		
			}
		catch(NumberFormatException e2) {
			System.out.println();
			System.out.println("Please Enter Valid Input");
			System.out.println();
		}
	}

	}
	public void searchByDate()throws SQLException {
	
		while(true) {
			try {
		
				System.out.println();
		System.out.println("Enter Date");
		String sd1=sc.nextLine();
		LocalDate ld1=LocalDate.parse(sd1);
		System.out.println("Enter Date");
		String sd2=sc.nextLine();
		LocalDate ld2=LocalDate.parse(sd2);
		System.out.println();
		
           dao.searchByDate(ld1, ld2);
           
           List<LeaveRequest>list1=dao.searchByDate(ld1,ld2);
           

           
           if(list1.size()>0) {

				System.out.println();
			System.out.println("All the List Here");
			System.out.println();

                for(LeaveRequest e:list1){
                    System.out.println(e);
					System.out.println();
                }
                break;
           		}
           else {
				System.out.println();
        	   System.out.println("No Record Found");
				System.out.println();
        	   	break;
           }
			}
			catch(DateTimeParseException e3) {
				System.out.println();
				System.out.println("Please Enter Valid Input In [YYYY-MM-DD] Format");
				System.out.println();
			}
		}
	}
	public void removeEmployee()throws SQLException {
		
		while(true) {
			
			try {
				System.out.println();
		System.out.println("Enter Id ");
		int id=Integer.parseInt(sc.nextLine());
		
		int x= dao.removeEmployee(id);
		
		if(x>0) {
			System.out.println();
			System.out.println("Employee Removed");
			System.out.println();
			break;
		}
		else {
			System.out.println();
			System.out.println("Record Not Found");
			System.out.println();
			
		}
			}
			catch(NumberFormatException e4) {
				System.out.println();
				System.out.println("Please Enter Valid Input");
				System.out.println();
			}
		}
	}

}
