class CompMain{
	
	
	 public static void main(String args[]){
		 
		 Comp c;
		 c=new Comp();
		 
		 c.color="black";
		 c.madeIn="chaina";
		 c.brand="hp";
		 c.price=240000;
		 c.storage=512;
		 
		 c.start();
		 
		 c.show();
		 System.out.println("Computer color: "+c.color);
		 System.out.println("Computer madein: "+c.madeIn);
		 System.out.println("Computer brand: "+c.brand);
		 System.out.println("Computer price: "+c.price);
		 System.out.println("Computer storage: "+c.storage+"GB");
		 
		 c.stop();
		 
	 }
}