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

    @Override
    public void actionPerformed(ActionEvent e) {
        Ball ball = new Ball(getWidth()/2,getHeight()/2) {
        };
        ballList.add(ball);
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
