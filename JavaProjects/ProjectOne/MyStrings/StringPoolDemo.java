package MyStrings;


/**
 * Write a description of class StringPoolDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class StringPoolDemo
{
    public static void main(String[] args) {
        String s1 = "Java";
        String s2 = "Java";
        
        String s3 = new String("Java");
        
        System.out.print("\n" + (s1 == s2)); //true
        System.out.print("\n" + (s1 == s3)); //false
        System.out.print("\n" + s1.equals(s3)); //true
    }
}