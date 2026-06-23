import java.util.Scanner;

public class Studentinfo {
    static void main() {
        Scanner input = new Scanner(System.in);
        //student information

        System.out.println("Enter Full Name");
        String fullName = input.nextLine();

        System.out.println("Enter Index Number");
        String indexNumber = input.nextLine();

        System.out.println("Enter Age");
        int age = input.nextInt();

        System.out.println("Enter Student Gender(Male/Female");
        String gender = input.nextLine();

        System.out.println("Enter Department");
        String department = input.nextLine();

        System.out.println("Enter Level");
        int level = input.nextInt();

        System.out.println("Enter GPA");
        double GPA = input.nextDouble();

        //Adult status
        String adultStatus = (age >- 18) ? "YES" : "NO";

        //Academic classification
        String academicClass;
        if (GPA >- 3.5 && GPA <- 4.0) {
            System.out.println("First Class");
        }else if (GPA >- 3.0 && GPA < 3.5){
            System.out.println("Second Class Upper");
        }else if (GPA >- 2.5 && GPA < 3.0){
            System.out.println( "Second Class Lower");

        }else {
            System.out.println("Pass") ;
        }





    }
}
