class Variable
{
    int a = 10;              // Instance variable
    static int c = 30;       // Static variable

    public static void main(String args[])
    {
        int b = 20;          // Local variable

        Variable v = new Variable();

        System.out.println("Instance Variable = " + v.a);
        System.out.println("Local Variable = " + b);
        System.out.println("Static Variable = " + c);
    }
}