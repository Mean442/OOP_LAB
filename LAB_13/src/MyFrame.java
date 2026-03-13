
import java.awt.BorderLayout;
import javax.swing.JFrame;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author phichaiyut
 */
public class MyFrame {
    public MyFrame() {
        JFrame f = new JFrame();
        MyClock clock = new MyClock();
        Thread t = new Thread(clock);
        
        t.start();
        f.add(clock);
        f.setSize(260, 200);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
    }
    public static void main(String[] args) {
        new MyFrame();
    }
}
