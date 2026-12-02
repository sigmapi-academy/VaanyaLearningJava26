package MyArrayClasses;
import java.util.*;

public class q11
{
    public static void main(String[] args){
        int size = 5;
        Scanner sc= new Scanner(System.in);
        String countryarr[]=  new String[size];
        String capitalarr[]= new String[size];
        int i=0;

        System.out.print("\fEnter the "+size+" country names: ");
        for(i=0;i<countryarr.length;i++){
            countryarr[i]=sc.nextLine();
        }

        System.out.print("Enter the "+size+" capital names (Respective to the countries): ");
        for(i=0;i<countryarr.length;i++){
            capitalarr[i]=sc.nextLine();
        }
        System.out.print("\n"+String.format("%-30s%-30s","Country","Capital"));
        for(i=0;i<countryarr.length;i++){

            System.out.print("\n"+String.format("%-30s%-30s",countryarr[i],capitalarr[i]));
        }

    }
}

