import java.util.*;
class CelciusToFahrenheit
{
    public static void main(String[]args)
    {
        double celcius,fahrenheit;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Temperature in Celcius");
        celcius=sc.nextDouble();
        fahrenheit = (celcius*9/5)+32;
        System.out.println(celcius+"degree Celcius is equal to "+fahrenheit+"degree fahrenheit");
    }
}