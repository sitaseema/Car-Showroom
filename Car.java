import java.util.Scanner;

public class Car extends Showroom implements Utility{
   
   int id;
   String carName;
   String model;

   static Scanner sc=new Scanner(System.in);
   
   
    public void setDetails()
   {
    System.out.println("setting details...");

    System.out.println("Enter id :");
    id=sc.nextInt();
    System.out.println("Enter car name :");
    carName=sc.next();
    System.out.println("Enter model :");
    model=sc.next();
    System.out.println("Enter showroom name :");
    showroomName=sc.next();
   }
   public void getDetails()
   {
    System.out.println("getting details...");
    System.out.println(" id "+id);
    System.out.println(" car name : "+carName);
    System.out.println(" car model : "+model);
    System.out.println(" showroom name ; "+showroomName);
   }
}