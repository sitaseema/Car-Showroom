import java.util.Scanner;

public class  Employee extends Showroom implements Utility{

   int id;
   String empName;
   String address;
   

   
   static Scanner sc=new Scanner(System.in);
   
   public void setDetails()
   {
    System.out.println("setting details...");

    System.out.println("Enter id : ");
    id=sc.nextInt();
    System.out.println("Enter Name : ");
    empName=sc.next();
     System.out.println("Enter address : ");
    address=sc.next();
    System.out.println("Enter showroom name : ");
    showroomName=sc.next();
   }
   public void getDetails()
   {
    System.out.println("getting details...");

    
    System.out.println(" id : "+id);
    System.out.println(" name : "+empName);
    System.out.println(" address : "+address);
   
    System.out.println(" showroom name : "+showroomName);
   }
}