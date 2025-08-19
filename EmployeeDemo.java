
public class EmployeeDemo {

	public static void main(String[] args) {
		//Creating an employee object
		Employee e1 = new Employee(100,"Kumar","Developer",20000);
		
		//e1.id=100;
		//e1.name="Kumar";
		//e1.designation="Developer";
		//e1.salary=20000;
		
		e1.displayDetails();
		
		float x = e1.calculateGrossSalary(10.5f);
		System.out.println("Gross salary of "+e1.getName()+" "+x);
		//System.out.println("Gross salary of "+e1.getName()+" "+e1.calculateGrossSalary(10.5f));
		
		EmployeeDataProcessor ep = new EmployeeDataProcessor();
		
		Employee r = ep.processData(e1);
		//e1.displayDetails();
		System.out.println("Result:"+r.getEmpCode());
		
		
		//Employee e2 = new Employee();
		
		/*e2.id=101;
		e2.name="Ravi";
		e2.designation="Tester";
		e2.salary=20000;
		e2.displayDetails();
		Employee e3 = new Employee(103,"Vimal","Project Lead",30000);
		e3.displayDetails();
		*/
		

	}

}
