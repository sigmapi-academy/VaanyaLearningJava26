package MyStrings;
import java.util.*;


/**
 * Write a description of class SubstringDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SubstringDemo
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str, subStr;
        System.out.print("\nEnter any string: ");
        str = sc.next(); //input any word
        System.out.print("\nInput a valid start index to get substring: ");
        int startIndex = sc.nextInt();
        subStr = str.substring(startIndex);
        System.out.print("\nSubstring from "+startIndex + " is: " + subStr);
    }
    
    /**
     * @param str String Enter any string
     * @param si int Enter valid start index
     * @param ei int Enter valid end index
     */
    public static String mySubString(String str,int si, int ei){
        String subStr=str.substring(si,ei);
        return subStr;
    }
    
    /**
     * @param str String Enter any string 
     */
    public static void splittingString(String str){
        String[] words = str.split(" ");
        for(String word : words){
            System.out.print("\n"+word);
        }
        System.out.print("\nNumber of words: " + words.length);
    }
    
    /**
     * @param str String Enter any string 
     * @param limit int Enter the limit of split
     */
    public static void splittingStringWithLimits(String str, int limit){
        String[] words = str.split(" ", limit);
        for(String word : words){
            System.out.print("\n"+word);
        }
        System.out.print("\nNumber of substrings: " + words.length);
    }
}