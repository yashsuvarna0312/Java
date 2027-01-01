//Moving Ball animation
import java.applet.*;
import java.awt.*;

public class MovingBall extends Applet implements Runnable
{
    int x = 10;
    Thread t;

    public void init()
    {
        t = new Thread(this);
        t.start();
    }

    public void run()
    {
        while(true)
        {
            x = x + 5;

            if(x > getWidth())
                x = 0;

            repaint();

            try
            {
                Thread.sleep(100);
            }
            catch(Exception e)
            {
            }
        }
    }

    public void paint(Graphics g)
    {
        g.setColor(Color.BLUE);
        g.fillOval(x, 100, 50, 50);
    }
}