package smsprj.sms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class StudentRegistration {
	static private HashMap<Integer,Student> sms = new HashMap<Integer, Student>();
	Scanner sc = new Scanner(System.in)	;
	void addStudent() {
	System.out.println("Enter Student Details");
	System.out.println("Enter student ID");
	int id=sc.nextInt();
	System.out.println("Enter Student Name");
	String name = sc.next();
	System.out.println("Enter student usn");
	String usn = sc.next();
	System.out.println("Enter Student Sem");
	int sem = sc.nextInt();
	System.out.println("Enter Student Email");
	String email = sc.next();
	System.out.println("Enter Student Contact");
	long contact = sc.nextLong();
	System.out.println("Enter Department details");
	int deptid = sc.nextInt();
	System.out.println("Enter Department name");
	String deptname = sc.next();
	Dept dept = new Dept(deptid, deptname);
	Student std = new Student(id, name, usn, sem, email, contact, dept);
	if(!sms.containsKey(id))
	    sms.put(id, std);
	else
		System.out.println("Student Already Registered");
    }
	void removestudent(int stdID) {
		System.out.println("enter student id");
		int stdid = sc.nextInt();
		if(sms.containsKey(stdid))
		{
			sms.remove(stdid);
		}
		else {
			System.out.println("no student by that ID");
		}
	}
	Student searchStd(int stdID) {
		return sms.get(stdID);
	}
	void printStd() {
		System.out.println(sms);
	}
	List<Student> searchByDept(String dept)
	{
		List<Student> l = new ArrayList<Student>();
		for(Student st :sms.values())
		{
			if(st.getStdDept().getDeptName().equalsIgnoreCase(dept));
			l.add(st);
		}
		return l;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentRegistration sms1 = new StudentRegistration();
		Scanner in = new Scanner(System.in);
		while(true)
		{
			System.out.println("\n1 Add Student");
			System.out.println("2 Remove Student by id");
			System.out.println("3 search Student by id");
			System.out.println("4 print Student");
			System.out.println("5 search by dept");
			System.out.println("6 Exit");
			System.out.println("enter your choice");
			int ch = in.nextInt();
			in.nextLine();
			switch(ch)
			{
					case 1:
					{
						sms1.addStudent();
						break;
					}
					case 2:
					{
						System.out.println("enter the student");
						int id = in.nextInt();
						sms1.removestudent(id);
						break;
						
					}
					case 3:
					{
						System.out.println("search the student id ");
						int id = in.nextInt();
						Student std = sms1.searchStd(id);
						if(std!=null)
						{
							System.out.println(std);
						}
						else {
							System.out.println("no student found");
						}
						break;
						
					}
					case 4:
					{
						sms1.printStd();
						break;
						
					}
					case 5:
					{
						System.out.println("enter the department");
						String stddpt = in.next();
						List<Student> dept = sms1.searchByDept(stddpt);
						if(dept!=null) {
							for(Student st : dept) {
								System.out.println(st);
							}
						}	
						break;
					}
					case 6:
					{
						
						System.out.println();
						System.exit(0);
					}
			}		

			
		}
		

	}

}
