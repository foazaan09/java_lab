import java.util.*;
class GradeSystem()
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter percentage ");
        double p = sc.nextDouble();
        if(p>=90.0)
        {
            System.out.println("Grade A");
        }
        else if(p>=80.0)
        {
            System.out.println("Grade B");
        }
        else if(p>=70.0)
        {
            System.out.println("Grade C");
        }
        else if(p>=60.0)
        {
            System.out.println("Grade D");
        }
        else if(p>=40.0)
        {
            System.out.println("Grade E");
        }
        else
        {
            System.out.println("Grade F");
        }
    }
}