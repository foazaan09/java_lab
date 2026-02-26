import java.util.*;
class Rectangle
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length and width of the rectangle");
        int len = sc.nextInt();
        int wid = sc.nextInt();
        int area = len*wid;
        int perimeter = 2*(len+wid);
        System.out.println("Area of the rectangle: "+area);
        System.out.println("Perimeter of the rectangle: "+perimeter);
    }
}