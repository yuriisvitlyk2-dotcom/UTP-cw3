import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BallPanel extends Panel implements Runnable, ActionListener {
    List<Ball> ballList;

    BallPanel(){
        ballList = new ArrayList<>();
        new Thread(this).start();
    }


    public void paint(Graphics g){
        synchronized (ballList){
            for (Ball ball : ballList){
                ball.draw(g);
            }
        }
    }
    public void shake() {
        synchronized (ballList) {
            for (Ball ball : ballList) {
                ball.wakeUp();
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int startX = getWidth() / 2;
        int startY = getHeight() / 2;

        Ball ball = new Ball(startX, startY) {
            @Override
            protected boolean collidingX() {
                int nextX = x + vx;
                return nextX - 5 < 0 || nextX + 5 > getWidth();
            }

            @Override
            protected boolean collidingY() {
                int nextY = y + vy;
                return nextY - 5 < 0 || nextY + 5 > getHeight();
            }
        };

        synchronized (ballList) {
            ballList.add(ball);
        }
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()){
            repaint();
            try {
                Thread.sleep(33);
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
