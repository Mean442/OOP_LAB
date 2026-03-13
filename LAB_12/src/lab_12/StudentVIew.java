/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_12;

import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.io.*;

/**
 *
 * @author phichaiyut
 */
public class StudentVIew {

    public StudentVIew() {
        JFrame f = new JFrame();

        JPanel MainPanel = new JPanel(new GridLayout(4, 1));

        JPanel IDPanel = new JPanel(new GridLayout(1, 2));
        JLabel ID = new JLabel("ID:");
        JTextField text1 = new JTextField();
        IDPanel.add(ID);
        IDPanel.add(text1);

        JPanel NamePanel = new JPanel(new GridLayout(1, 2));
        JLabel Name = new JLabel("Name:");
        JTextField text2 = new JTextField();
        NamePanel.add(Name);
        NamePanel.add(text2);

        JPanel MoneyPanel = new JPanel(new GridLayout(1, 2));
        JLabel Money = new JLabel("Money:");
        JTextField text3 = new JTextField("0");
        MoneyPanel.add(Money);
        MoneyPanel.add(text3);

        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton btnDeposit = new JButton("Deposit");
        JButton btnWithdraw = new JButton("Withdraw");
        btnPanel.add(btnDeposit);
        btnPanel.add(btnWithdraw);

        btnDeposit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int money = Integer.parseInt(text3.getText());
                money = money + 100;
                text3.setText(String.valueOf(money));

            }
        });

        btnWithdraw.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int money = Integer.parseInt(text3.getText());
                money = money - 100;
                text3.setText(String.valueOf(money));

            }
        });
        //load file
        File file = new File("Student.dat");

        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                text1.setText(br.readLine());
                text2.setText(br.readLine());
                text3.setText(br.readLine());
            } catch (Exception e) {
                e.printStackTrace();
            }

            //save file
            f.addWindowListener(new WindowAdapter() {

                @Override
                public void windowClosing(WindowEvent e) {
                    try (PrintWriter pw = new PrintWriter(new FileWriter("student.dat"))) {

                        pw.println(text1.getText());
                        pw.println(text2.getText());
                        pw.println(text3.getText());

                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }

                }

            });

        }

        MainPanel.add(IDPanel);
        MainPanel.add(NamePanel);
        MainPanel.add(MoneyPanel);
        MainPanel.add(btnPanel);
        f.add(MainPanel);
        f.setSize(300, 200);
        f.setVisible(true);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new StudentVIew();
    }
}
