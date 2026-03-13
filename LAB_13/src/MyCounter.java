import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MyCounter extends JLabel implements Runnable {

    int hour;
    int min;
    int sec;

    boolean running = true;

    public MyCounter(){

        setFont(new Font("Arial", Font.BOLD, 60));

        addMouseListener(new MouseAdapter(){
            public void mouseClicked(MouseEvent e){
                running = !running; 
            }
        });

    }

    public void run(){

        while(true){

            if(running){

                String time = String.format("%02d:%02d:%02d", hour, min, sec);
                setText(time);

                sec++;

                if(sec == 60){
                    sec = 0;
                    min++;
                }

                if(min == 60){
                    min = 0;
                    hour++;
                }

            }

            try{
                Thread.sleep(1000);
            }catch(Exception e){
                e.printStackTrace();
            }

        }

    }
}