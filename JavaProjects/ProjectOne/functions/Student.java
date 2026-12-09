package functions;
import java.util.*;


/**
 * Write a description of class Student here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Student
{
    private int rollNum;
    private String name;
    private String mobileNum;
    private String email;
    
    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter roll number: ");
        rollNum = sc.nextInt();
        sc.nextLine(); //remove the keyboard buffer
        System.out.print("Enter name: ");
        name = sc.nextLine();
        System.out.print("Enter mobile number: ");
        mobileNum = sc.next();
        System.out.print("Enter email: ");
        email = sc.next();
    }
    
    public void display(){
        System.out.print("\n======Student Record =====");
        System.out.print("\nRoll number: " + rollNum +
        "\nName: " + name + "\nMobile Number: " + mobileNum+
        "\nEmail: " + email+"\n");
    }
}