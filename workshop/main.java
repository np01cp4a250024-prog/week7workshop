package workshop;


/**
 * Write a description of class main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class main
{
    public static void main(String[] args){
    book b1= new book();
    b1.title= "Java";
    b1.author="Sandesh";
    b1.price=10000;
    System.out.println("TITLE:"+b1.title);
    System.out.println("AUTHOR:"+b1.author);
    System.out.println("PRICE:"+b1.price);
    
    book b2= new book();
    b2.title= "C++";
    b2.author="Aryan";
    b2.price=10000;
    System.out.println("TITLE:"+b2.title);
    System.out.println("AUTHOR:"+b2.author);
    System.out.println("PRICE:"+b2.price);
    
    //q2
    rectangle w1=new rectangle();
    w1.length=10;
    w1.breadth=5;
    w1.area=w1.length*w1.breadth;
    System.out.println("LENGTH="+w1.length);
    System.out.println("BREADTH="+w1.breadth);
    System.out.println("AREA="+w1.area);
    
    
    //q3
    employeee e1= new employeee();
    e1.id=01;
    e1.name="Aryan";
    e1.salary=70000;
    System.out.println(e1.id+"\n" +e1.name+"\n" +e1.salary);
    employeee e2= new employeee();
    e2.id=02;
    e2.name="Jenish";
    e2.salary=60000;
    System.out.println(e2.id+"\n" +e1.name+"\n" +e2.salary);
    employeee e3= new employeee();
    e3.id=03;
    e3.name="manxe";
    e3.salary=60000;
    System.out.println(e3.id+"\n" +e3.name+"\n" +e3.salary);
    if(e1.salary>e2.salary && e1.salary>e3.salary)
        {
            System.out.println("This employ has maximum salary:"+e1.name +"\n"+e1.salary); 
        }
        else if (e2.salary>e1.salary && e2.salary>e3.salary)
        {
            System.out.println("This employ has maximum salary:"+e2.name+"\n"+e2.salary);
        }
        else if(e3.salary>e1.salary && e3.salary>e2.salary)
        {
            System.out.println("This employ has maximum salary:"+e3.name+"\n"+e3.salary);
        }
        
        
        //q4
        
        laptop l1=new laptop("Asus",16,380000);
        laptop l2=new laptop("Acer",8,280000);
        laptop l3=new laptop("Dell",32,80000);
        
        if(8<l1.ram){
        System.out.println("ram greater than 8gb="+l1.ram +""+l1.brand);
        }
        if(8<l2.ram){
        System.out.println("ram greater than 8gb="+l2.ram+""+l2.brand);
        }
         if(8<l3.ram){
        System.out.println("ram greater than 8gb="+l3.ram+""+l3.brand);
        }
        
        //q5
        mobile m1=new mobile("Samsung",18000);
        mobile m2=new mobile("Apple",15000);
        mobile m3=new mobile("Redmi",10000);
        m1.isaffordable();
        m2.isaffordable();
        m3.isaffordable();
        
        
        //q6
        result r1=new result(78,85,95);
        result r2=new result(38,65,55);
        
        r1.caltotal();
        r1.calpercentage();
        r1.res();
        
        
        r2.caltotal();
        r2.calpercentage();
        r2.res();
        
        
        
        //scenerios question //main method
        
        bankaccount z1= new bankaccount(34516,"Aryan",1000000);
        bankaccount z2= new bankaccount(12345,"Muskan",100000);
        
       
        System.out.println("Acc number ="+z1.num+"\n"+"Name ="+z1.name+"\n"+"Balance ="+z1.balance);
         z1.deposit(5000);
         z1.withdraw(10000);
         z1.disbalance();
       
        
        System.out.println("Acc number ="+z2.num+"\n"+"Name ="+z2.name+"\n"+"Balance ="+z2.balance);
        z2.deposit(50000);
        z2.withdraw(100000);
        z2.disbalance();
    }
}