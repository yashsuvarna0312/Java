class Test
{
            static synchronized void show()
          {
             System.out.println("Static synchronized method");
           }
                  public static void main (String[] args)
                  {
                     Test.show();
                   }
}
