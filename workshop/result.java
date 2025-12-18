package workshop;


/**
 * Write a description of class result here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class result
{
    int sub1;
    int sub2;
    int sub3;
    int total;
    double percentage;
    public result(int sub1, int sub2, int sub3){
    this.sub1=sub1;
    this.sub2=sub2;
    this.sub3=sub3;
    
    }
    public void caltotal(){
    total= sub1+sub2+sub3;
    
    }
    public void calpercentage(){
    percentage= total/3;
    }
    void res(){

        System.out.println("Subject 1: " + sub1);
        System.out.println("Subject 2: " + sub2);
        System.out.println("Subject 3: " + sub3);
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");
    }
}