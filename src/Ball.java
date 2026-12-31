import java.awt.*;
import java.util.Random;

public class Ball implements Runnable{
    protected int x;
    protected int y;
    protected int vx;
    protected int vy;
    protected int speed;
    protected Thread thread;

    Ball(int x, int y){
        this.x = x;
        this.y = y;
        Random rand = new Random();
        vx = rand.nextInt(6)-3;
        speed = rand.nextInt(10)+20;
        thread = new Thread();
        thread.start();
    }

    void draw(Graphics g){
        g.fillOval(x-5, y-5, 10, 10);
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()){
            x = x * vx;
            y = y * vy;
            try {
                Thread.sleep(speed);
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
