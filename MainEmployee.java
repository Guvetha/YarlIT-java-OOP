/*
class MainEmployee{
	
	 public static void main (String args[]){
	      Employee empl =new Employee();
		  empl.setEmployee();
		  empl.calBonous();
		  empl.getEmployee();
	 }
}
*/	 



class MainEmployee{
	
	 public static void main (String args[]){
	      Employee empl =new Employee();
		  empl.setEmployee( 101,"guve",150000);
		  empl.calBonous();
		  empl.getEmployee();
		  
		  Employee emp2 =new Employee();
		  emp2.setEmployee( 102,"tisha",80000);
		  emp2.calBonous();
		  emp2.getEmployee();
		  
		  Employee emp3 =new Employee();
		  emp3.setEmployee( 103,"mani",50000);
		  emp3.calBonous();
		  emp3.getEmployee();
		  
     }
	
	
	
}