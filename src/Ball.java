import java.awt.*;
import java.util.Random;

public abstract class Ball implements Runnable{
    protected int x;
    protected int y;
    protected int vx;
    protected int vy;
    protected int speed;
    protected Thread thread;
    static final Object MONITOR = new Object();

    Ball(int x, int y){
        this.x = x;
        this.y = y;
        Random rand = new Random();
        vx = rand.nextInt(6)-3;
        vy = rand.nextInt(6)-3;
        speed = rand.nextInt(10)+20;
        thread = new Thread(this);
        thread.start();
    }

    void draw(Graphics g){
        g.fillOval(x-5, y-5, 10, 10);
    }

    abstract boolean collidingX();
    abstract boolean collidingY();

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()){
            x = x + vx;
            y = y + vy;
            if (collidingX()){
                vx = vx * -1;
                x += vx;
                synchronized (MONITOR) {
                    try {
                        MONITOR.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
            if (collidingY()){
                vy = vy * -1;
                y += vy;
                synchronized (MONITOR) {
                    try {
                        MONITOR.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
            try {
                Thread.sleep(speed);
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    public void wakeUp() {
        synchronized (thread) {
            thread.notifyAll();
        }
    }
}
