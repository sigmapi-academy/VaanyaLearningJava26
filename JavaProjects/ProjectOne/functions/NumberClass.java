package functions;


/**
 * Write a description of class NumberClass here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class NumberClass
{
    public static boolean isPrime(int num){
        int d;
        if(num > 2 && num % 2 == 0 ||(num == 1)){
            return false;
        }
        
        for(d = 3; d <= Math.sqrt(num); d+=2){
            if(num % d == 0){    
                return false;
            }
        }
        return true; // number is prime
    }
    
    public static int hcf(int x, int y){
        int h=0;
        int i=1;
        for(i=1;i<= x && i<= y;i++){
            if(x%i==0){
                if (y%i==0){
                    h=i;
                }
            }
        }
        return h;
    }
    public static boolean iscoprime(int x, int y){
        return hcf(x,y)==1;
    }
    
    public static int lcm(int x, int y) {
        return (x*y)/hcf(x,y);
    }
}