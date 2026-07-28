import java.util.Scanner;
class Swap{
public static void main (String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("enter value a");
int a = sc.nextInt();
System.out.println("enter value b");
int b =sc.nextInt();
int c=a;
a=b;
b=c;
System.out.println("after swap" +a);
System.out.println("after swap" +b);
}
}
 
