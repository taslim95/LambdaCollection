package Predicates;

import java.util.ArrayList;
import java.util.function.Predicate;

//1.create a Class
class Employee
{//here we have 3 Variables
	String ename;
	int salary;
	int experience;

	Employee(String name,int sal, int  exp)//it is a default Constructor
	{
		//assigning the value to variables
		ename =name;
		salary= sal;
		experience=exp;
	}
}
public class Demo2 {
	public static void main(String[] args)
	{
		//EX :1
		Employee emp=new Employee("John",20000,2);
		// emp obj---> return name if sal>30k exp>3
//creating Lambda Expression here for Employee
		//extracting salary>30000 and Expreince>3 in LAmbda expression for 2 argumented parameter
		Predicate<Employee> pr=e->(e.salary>30000 && e.experience>3);
		System.out.println(pr.test(emp));
		//Ex :2
		ArrayList<Employee> a1=new ArrayList<Employee>();
		a1.add(new Employee("John",50000,5));
		a1.add(new Employee("David",20000,2));
		a1.add(new Employee("Scott",30000,3));
		a1.add(new Employee("Francis",40000,6));
		//using Advance For Loop
		for(Employee e:a1)
		{
			if (pr.test(e))
			{
				System.out.println(e.ename+"  Salary is "+ e.salary);
			}
		}

		
	}
}
