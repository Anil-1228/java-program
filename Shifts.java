import java.util.Scanner;
class Shifts{
    public static void main ( String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println( "enter a number");
        int a = sc.nextInt();
        if((a>>1)<<1==a)
        {
            System.out.println("number is even");
        }
        else
        {
            System.out.println("number is odd");
        }
        
    }
}