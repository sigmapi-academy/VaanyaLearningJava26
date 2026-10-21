package MyArrayClasses;
import java.util.*;


/**
 * Write a description of class DataInputInArray here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DataInputInArray
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("\fEnter number of elements in arr[]: ");
        int n = sc.nextInt();
        int i, arr[] = new int[n];
        for(i = 0; i < arr.length; i++){
            System.out.print("Enter any integer value in arr[" + i + "]: ");
            arr[i] = sc.nextInt();
        }
        //printing array elements
        System.out.print("\narr[]: [");
        for(i = 0; i < arr.length-1; i++){
            System.out.print(arr[i]+", ");
        }
        System.out.print(arr[i]+"]\n ");
    }
}