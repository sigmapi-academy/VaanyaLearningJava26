package MyStrings;


/**
 * Write a description of class CharAtDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CharAtDemo
{
    public static void main(String[] args){
        System.out.print("\f");
        String s = "Java Programming";
        int i;
        for(i = 0; i < s.length(); i++){
            System.out.print("\n" + s.charAt(i));
        }
    }
}