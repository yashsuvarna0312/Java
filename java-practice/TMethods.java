class Th extends Thread
{
    public void run()
    {
        for(int i=0;i<=5;i++)
        {
            try
            {
                 Thread.sleep(1000);
             }
              catch (Exception e)
             {
              }
            System.out.println(i);
        }
    }
}

class TMethods
{
    public static void main(String args[])
    {
        Th t1 = new Th();

        System.out.println("ID=" + t1.threadId());

        System.out.println("Name of Thread is " + t1.getName());

        t1.setName("Yash");

        System.out.println("Name of thread after changing its name " + t1.getName());

        System.out.println("Priority of thread is " + t1.getPriority());

        t1.setPriority(10);

        System.out.println("Priority of Thread after changing is " + t1.getPriority());

        t1.start();
    }
}