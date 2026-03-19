class MainPen{

     public static void main(String args[]){

            Pen p; //declaration
			p=new Pen();//memory allocation 
			
			p.color="Red";
            p.madeIn="Srilanka";
			p.brand="Ten";
			p.height=10.5;
			p.price=100;

           
		    p.write();
			
			System.out.println("pen color:"+p.color);
			System.out.println("pen madein:"+p.madeIn);
			System.out.println("pen brand:"+p.brand);
			System.out.println("pen height:"+p.height);
			System.out.println("pen price:"+p.price);

}




}