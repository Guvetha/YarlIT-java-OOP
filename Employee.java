/*
class Employee{
		
		int emp_id;
		String emp_name;
		double emp_salary;
		double bonous;
		double total;
		
		void setEmployee(){
		    emp_id=1000;
			emp_name="Guvetha";
			emp_salary=50000;
		}

        void calBonous(){
		    if(emp_salary<=100000){
			    bonous=(emp_salary*0.1);
			}
			else{
			    bonous=(emp_salary*0.05);
			}
			total=(bonous+emp_salary);
		}
		
		void getEmployee(){
		     
			 System.out.println("id :"+emp_id);
		     System.out.println("name :"+emp_name);
		     System.out.println("salary :"+emp_salary);
		     System.out.println("Bonous :"+bonous);
		     System.out.println("Total :"+total);
		}
}
*/

class Employee{
		
		int emp_id;
		String emp_name;
		double emp_salary;
		double bonous;
		double total;
		
		void setEmployee(int emp_ids,String emp_names,double emp_salaries){
		    emp_id=emp_ids;
			emp_name=emp_names;
			emp_salary=emp_salaries;
		}

        void calBonous(){
		    if(emp_salary<=100000){
			    bonous=(emp_salary*0.1);
			}
			else{
			    bonous=(emp_salary*0.05);
			}
			total=(bonous+emp_salary);
		}
		
		void getEmployee(){
		     
			 System.out.println("id :"+emp_id);
		     System.out.println("name :"+emp_name);
		     System.out.println("salary :"+emp_salary);
		     System.out.println("Bonous :"+bonous);
		     System.out.println("Total :"+total);
		}
}