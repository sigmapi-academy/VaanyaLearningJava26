package MyStrings;


/**
 * Write a description of class ImmutabilityDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ImmutabilityDemo
{
    public static void main(String[] args){
        String s1 = "Hello";
        String s2 = s1;
        s1 = s1.concat(" World");
        System.out.print("\n" + s1);
        System.out.print("\n" + s2);
    }
}