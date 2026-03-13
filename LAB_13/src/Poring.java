
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.*;
import java.awt.event.*;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author phichaiyut
 */
public class Poring {

    static int count = 0;

    public Poring() {
        count++;
        JFrame f = new JFrame();

        JPanel MainPanel = new JPanel(new BorderLayout());
        ImageIcon icon = new ImageIcon(getClass().getResource("poring.png"));
        JLabel Mainimg = new JLabel(icon);
        JLabel number = new JLabel("" + count);
        MainPanel.add(Mainimg, BorderLayout.CENTER);
        MainPanel.add(number, BorderLayout.EAST);

        Mainimg.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                f.dispose();
            }

        });
        f.add(MainPanel);
        f.setSize(300, 250);
        f.setVisible(true);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        f.setResizable(false);

    }

    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            new Poring();
            
        }
    }
}
