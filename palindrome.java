import java.util.Scanner;
class Palindrome
{
   public static void main(String args[])
{
     Scanner sc=new Scanner(System.in);
       System.out.println("enter a number");
       int a = sc.nextInt();
       int OrignalNumber=a;
       int Reverse=0;
         while(a>0) 
{
         int Remainder=a%10;
         Reverse= Reverse*10 + Remainder;
         a=a/10;
}
      if (Reverse == OrignalNumber)
{
     System.out.println( "its a palindrome");
}
else
{
System.out.println( "its not palindrome" );
}
}
}