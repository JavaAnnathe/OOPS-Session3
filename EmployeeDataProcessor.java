
public class EmployeeDataProcessor {
	
	public Employee processData(Employee e){
		System.out.println("Inside processData method");
		//e.designation="Manager";
	
		String s1 =e.getName();
		String s2 = e.getDesignation();
	
		String result = s1.toUpperCase()+s2.toUpperCase();
		e.setEmpCode(result);
		
		return e;
		
		
	}

}
