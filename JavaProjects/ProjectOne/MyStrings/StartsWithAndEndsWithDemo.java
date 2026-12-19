package MyStrings;


/**
 * Write a description of class StartsWithAndEndsWithDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class StartsWithAndEndsWithDemo
{
    public static void main(String[] args){
        System.out.print("\f");
        String s1 = "This is his fish";
        String s2 = "This";
        String s3 = "fish";
        
        System.out.print("\n"+ s1.startsWith(s2)); //true
        System.out.print("\n"+ s1.startsWith(s3)); //false
        System.out.print("\n"+s1.endsWith(s3)); //true
        System.out.print("\n"+s1.endsWith(s2)); //false
    }
}