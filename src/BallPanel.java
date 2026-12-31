import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BallPanel extends Panel implements Runnable, ActionListener {
    List<Object> ballList;

    BallPanel(){
        ballList = new ArrayList<>();
        new Thread(this).start();
    }


    public void paint(Graphics item){
        super.paint(item);
        synchronized (ballList){
            for (Object ball : ballList){}
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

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
