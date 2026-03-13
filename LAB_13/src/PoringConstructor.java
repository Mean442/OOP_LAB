
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author phichaiyut
 */
public class PoringConstructor {
    public PoringConstructor() {
        JFrame f = new JFrame();
        
        JButton add = new JButton("Add");
        
        
        add.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Poring();
            }
        });
        
        
        f.add(add);
        f.setSize(200, 100);
        f.setVisible(true);
//        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setResizable(false);
    }
    
    
    
    
    
    
    
    
    
    public static void main(String[] args) {
        new PoringConstructor();
    }
}
