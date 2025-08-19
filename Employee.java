
public class Employee {
	
	private int id;
	private String name;
	private String designation;
	private float salary;
	private String empCode;
	
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getDesignation() {
		return designation;
	}

	public float getSalary() {
		return salary;
	}

	public void setEmpCode(String empCode) {
		this.empCode = empCode;
	}
	
	public String getEmpCode(){
		
		return empCode;
		
	}
	public Employee(){
		
		System.out.println("Inside constructor");
	}
	
	public Employee(int empId,String empName, String empDesignation,int empSalary){
		
		id=empId;
		name=empName;
		designation=empDesignation;
		salary=empSalary;
		System.out.println("Inside parameterized constructor");
		
	}
	
	public void displayDetails(){
		System.out.println("Inside displayDetails method");
		System.out.println("id:"+id);
		System.out.println("Name:"+name);
		System.out.println("Designation:"+designation);
		System.out.println("Salary:"+salary);
	}
	
	public float calculateGrossSalary(float hra){
		System.out.println("Inside calculateGrossSalary method");
		float grossSalary = (salary *hra)+salary;
		
		return grossSalary;
		
		
	}
}
