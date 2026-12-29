class Display
{
    void show()
     {
          synchronized(this)
           {
              for(int i=1; i<=5; i++)
               {
                     System.out.println(i);
                }
            }
       }
}
public class yes
{
   public static void main(String[] args)
    {
       Display d= new Display();
        d.show();
     }

}
