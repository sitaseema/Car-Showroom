import java.util.Scanner;

interface Utility{

    public void setDetails();
    public void getDetails();
}

class Main{
    static Scanner sc=new Scanner(System.in);
    
    public static void main(String[] args)
    {
        System.out.println("=========== WELCOME TO SHOWROOM PROJECT ==========");
        

        showMenu();
        logic();

        

        
        
    }
    public static void showMenu()
        {
            System.out.println("here is the menu : ");
            System.out.println("1. Add Showroom");
            System.out.println("2. Add Employee");
            System.out.println("3. Add car");
            System.out.println("4. get Showroom Details");
            System.out.println("5. get Employee Details");
            System.out.println("6. get car Details");
            System.out.println("7.show menu");
            System.out.println("0. Exit");
        }


        public  static void logic()
        {
          String ch="Yes";
          int choice=800;

          Showroom[] sh=new Showroom[10];
          Employee[] emp=new Employee[10];
          Car[] c=new Car[10];

          int countShowroom=0;
          int countEmployee=0;
          int countCar=0;


            while(ch.equals("Yes"))
            {
                System.out.println("Enter choice :");
                choice=sc.nextInt();

                switch(choice)
                {
                    case 0:
                        System.out.println("Exit...");

                    
                    case 1 :
                        System.out.println("------Adding Showroom-------");
                        sh[countShowroom]=new Showroom();
                        System.out.println(sh[countShowroom]);
                        
                        System.out.println("calling set details...");
                        sh[countShowroom].setDetails();
                        countShowroom++;


                        break;
                    case 2 :
                        System.out.println("------Adding Employee-------");
                        emp[countEmployee]=new Employee();
                       
                        emp[countEmployee].setDetails();
                         countEmployee++;


                        break;
                    case 3 :
                        System.out.println("------Adding car-------");
                        c[countCar]=new Car();
                        
                        c[countCar].setDetails();
                        countCar++;
                        break;
                    case 4 :
                        System.out.println("------getting Showroom-------");
                        for(int i=0;i<countShowroom;i++)
                        {
                            sh[i].getDetails();
                        }
                        break;
                    case 5 :
                        System.out.println("------getting Employee Details-------");
                        for(int i=0;i<countEmployee;i++)
                        {
                            emp[i].getDetails();
                        }
                        break;
                    case 6 :
                        System.out.println("------getting car details-------");
                        for(int i=0;i<countCar;i++)
                        {
                            c[i].getDetails();
                        }
                        break;
                    case 7 :
                        System.out.println("------getting main menu-------");
                        break;
                    default :
                        System.out.println("Invalid choice...");
                        break;
                }

                System.out.println("Enter yes if you want to continue");
                ch=sc.next();
            }
        }
}