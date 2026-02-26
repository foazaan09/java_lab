class name
{
    string name;
    void display()
    {
        System.out.println("My name is "+name);
    }
    public static void main(String[]args)
    {
        name obj = new name();
        obj.name = "Foazaan Islam";
        obj.display();
    }
}