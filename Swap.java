import java.util.*;
class Swap()
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers to be swapped");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int temp;
        System.out.println("Before Swapping:"\t"Number 1:"+num1+" Number 2:"+num2);
        temp = num1;
        num1=num2;
        num2=temp;
        System.out.println("After Swapping:"\t"Number 1:"+num1+" Number 2:"+num2);
    }
}