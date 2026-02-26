import java.util.*;
class add
{
    public static void main(String[]args)
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter two number to be added");
        int a= sc.nextInt();
        int b= sc.nextInt();
        int sum = a+b;
        System.out.println("Sum of "+a+" and "+b+" is "+sum);
    }
}