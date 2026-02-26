import java.util.*;
class Reverse()
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to be reversed");
        int num = sc.nextInt();
        int rev=0,dig;
        while(num!=0)
        {
            dig=num%10;
            rev = (rev*10)+dig;
            num=num/10;
        }
        System.out.println("Reverse of "+num+" is "+rev);
    }
}