class ThisDemo
{
    int a = 10;

    void display()
    {
        int a = 200;
        System.out.println(a);
        System.out.println(this.a);
    }

    public static void main(String arg[])
    {
        ThisDemo obj = new ThisDemo();
        obj.display();
    }
}