package MyStrings;

/**
 * Write a description of class PrintUnicode here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PrintUnicode
{
    public static void printUnicodeValuesOfString(String str){
        int i;
        System.out.print("\f");
        for(i = 0; i < str.length()-1; i++){
            int value = str.charAt(i);
            System.out.print(value+", ");
        }
        int value = str.charAt(i);
        System.out.print(value+"\n");
    }
    
    public static String GenerateSmallCaseAlphabets(){
        char i;
        String sc = "";
        for(i = 'a'; i <= 'z'; i++){
            sc += i;
        }
        return sc;
    }
}