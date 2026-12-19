package MyStrings;


/**
 * Write a description of class EqualsDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class EqualsDemo
{
    public static void main(String[] args){
        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");
        String s4 = "Programming";
        
        System.out.print("\f"+ s1.equals(s2)); //true
        System.out.print("\n"+s2.equals(s3)); //true
        System.out.print("\n"+s3.equals(s4)); //false
        
        String s5 = "JAVA";
        System.out.print("\n"+s1.equalsIgnoreCase(s5)); //true
    }
}