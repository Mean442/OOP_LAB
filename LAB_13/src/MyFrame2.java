
import javax.swing.JFrame;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author phichaiyut
 */
public class MyFrame2 {
    public MyFrame2() {
        JFrame f = new JFrame();
        MyCounter counter = new MyCounter();
        Thread t = new Thread(counter);
        
        t.start();
        f.add(counter);
        f.setSize(260, 200);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
    }
    public static void main(String[] args) {
        new MyFrame2();
    }
}
