

import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;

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

        MainPanel.add(IDPanel);
        MainPanel.add(NamePanel);
        MainPanel.add(MoneyPanel);
        MainPanel.add(btnPanel);

        f.add(MainPanel);
        f.setSize(300, 200);
        f.setVisible(true);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // LOAD FILE
        File file = new File("student.dat");

        if (file.exists()) {

            try (BufferedReader br = new BufferedReader(new FileReader(file))) {

                text1.setText(br.readLine());
                text2.setText(br.readLine());
                text3.setText(br.readLine());

            } catch (Exception ex) {
                ex.printStackTrace();
            }

        }

        // DEPOSIT
        btnDeposit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int money = Integer.parseInt(text3.getText());
                money = money + 100;
                text3.setText(String.valueOf(money));

            }
        });

        // WITHDRAW
        btnWithdraw.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int money = Integer.parseInt(text3.getText());
                money = money - 100;
                text3.setText(String.valueOf(money));

            }
        });

        // SAVE FILE
        f.addWindowListener(new WindowAdapter() {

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

    public static void main(String[] args) {
        new StudentVIew();
    }
}