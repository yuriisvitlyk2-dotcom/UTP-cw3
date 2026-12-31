import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class MyFrame extends Frame {
    BallPanel ballPanel;
    Panel buttonPanel;
    Button addBall;
    Button shakePanel;

    MyFrame(){
        ballPanel = new BallPanel();
        addBall = new Button("Add Ball");
        shakePanel = new Button("Shake Balls");

        buttonPanel = new Panel();
        buttonPanel.setLayout(new FlowLayout());
        buttonPanel.add(shakePanel);
        buttonPanel.add(addBall);



        setLayout(new BorderLayout());
        add(ballPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        addBall.addActionListener(ballPanel);
        shakePanel.addActionListener(e -> ballPanel.shake());

        setSize(500,500);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        ballPanel.setBackground(Color.YELLOW);
        buttonPanel.setBackground(Color.GREEN);

    }

    static void main() {
        MyFrame frame = new MyFrame();

    }

}
