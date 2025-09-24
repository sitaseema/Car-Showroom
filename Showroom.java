import java.util.Scanner;

public class Showroom  implements Utility{

    int id;
    String showroomName;
    String address;
    int countCars;
    int countEmployees;

    
    
    static Scanner sc=new Scanner(System.in);
     
   public void setDetails()
   {
    System.out.println("setting details in showroom class...");
    System.out.println("Enter id : ");
    id=sc.nextInt();
    System.out.println("Enter Name : ");
    showroomName=sc.next();
    System.out.println("Enter Address : ");
    address=sc.next();
    System.out.println("Enter total number of cars : ");
    countCars=sc.nextInt();
    System.out.println("Enter total number of employees : ");
    countEmployees=sc.nextInt();

   }
   public void getDetails()
   {
    System.out.println("getting details...");
    System.out.println(" id : "+id);
    System.out.println(" name : "+showroomName);
    System.out.println(" address : "+address);
    System.out.println(" countEmployees : "+countEmployees);
    System.out.println(" countCars : "+countCars);
   }
}