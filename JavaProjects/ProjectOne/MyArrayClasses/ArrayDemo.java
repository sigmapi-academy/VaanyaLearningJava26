package MyArrayClasses;


/**
 * Write a description of class ArrayDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ArrayDemo
{
    public static void main(String[] args){
        System.out.print("\f"); //to clear the terminal window
        int[] arr = {10, 20, 30, 40};
        String[] colors = {"Red", "Blue", "Green", "Violet", "Yellow", "Brown"};
        
        int i;
        System.out.print("\narr[]: ");
        for(i = 0; i < arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        
        System.out.print("\ncolors[]: ");
        for(i = 0; i < colors.length; i++){
            System.out.print(colors[i]+" ");
        }
    }
}