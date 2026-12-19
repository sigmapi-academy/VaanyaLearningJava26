package MyStrings;


/**
 * Write a description of class StringConcatenation here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class StringConcatenation
{
    public static void main(String[] args){
        System.out.print("\f");
        String fname = "Vaanya";
        String lname = "Sharma";
        String name = fname + " " + lname;
        System.out.print("\n"+name); //Vaanya Sharma
        
        String s1 = "Java";
        String s2 = "Programming";
        System.out.print("\n"+s1.concat(" ").concat(s2)); //Java Programming
        
        String result = String.join(" ",fname, lname, "is learning", s1, s2);
        System.out.print("\n"+result);
        
        String fresult = String.format("%s %s is learning %s %s", fname, lname, s1, s2);
        System.out.print("\n"+result);
    }
}