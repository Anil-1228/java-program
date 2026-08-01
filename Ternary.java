import java.util.Scanner;
class Ternary{
 public static void main(String args[]){
Scanner Sc= new Scanner(System.in);
System.out.println("enter a value");
int a = Sc.nextInt();
System.out.println("enter b value");
int b = Sc.nextInt();
System.out.println(a>b ? "A is Big":a==b?"Equal":"B is Big" );
}
}

