package MyStrings;


/**
 * Write a description of class CompareToDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CompareToDemo
{
    public static void main(String[] args){
        System.out.print("\f");
        String s1 = "Rama";
        String s2 = "Rama";
        String s3 = "Ramm";
        
        System.out.print("\n"+s1.compareTo(s2)); //0
        System.out.print("\n"+s1.compareTo(s3)); //-ve value
        System.out.print("\n"+s3.compareTo(s2)); //+ve value
        
        String s4 = "RAMA";
        String s5 = "RAMM";
        System.out.print("\n"+ s1.compareToIgnoreCase(s4)); //0
        System.out.print("\n"+s4.compareToIgnoreCase(s5)); //-ve
        System.out.print("\n"+s5.compareToIgnoreCase(s4)); //+ve
    }
}