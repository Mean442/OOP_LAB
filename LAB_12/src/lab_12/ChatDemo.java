package lab_12;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.*;

public class ChatDemo {

    public ChatDemo() {

        JFrame f = new JFrame();

        JPanel MainPanel = new JPanel(new BorderLayout());

        JTextArea Screen = new JTextArea(20,45);
        Screen.setEditable(false);

        JTextField chat = new JTextField(45);

        JPanel btnPanel = new JPanel();
        JButton btnSubmit = new JButton("Submit");
        JButton btnreset = new JButton("Reset");

        btnPanel.add(btnSubmit);
        btnPanel.add(btnreset);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(chat,BorderLayout.CENTER);
        bottom.add(btnPanel,BorderLayout.SOUTH);

        MainPanel.add(Screen,BorderLayout.CENTER);
        MainPanel.add(bottom,BorderLayout.SOUTH);

        // RESET
        btnreset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Screen.setText("");
            }
        });

        // SUBMIT
        btnSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String message = chat.getText();

                DateTimeFormatter dtf =
                        DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");

                String time = dtf.format(LocalDateTime.now());

                Screen.append(time + " : " + message + "\n");

                chat.setText("");
            }
        });

        // LOAD FILE
        File file = new File("ChatDemo.dat");

        if(file.exists()){
            try(BufferedReader br = new BufferedReader(new FileReader("ChatDemo.dat"))){

                String line;

                while((line = br.readLine()) != null){
                    Screen.append(line + "\n");
                }

            }catch(Exception e){
                e.printStackTrace();
            }
        }

        // SAVE FILE
        f.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent e){

                try(PrintWriter pw = new PrintWriter(new FileWriter("ChatDemo.dat"))){

                    pw.print(Screen.getText());

                }catch(Exception ex){
                    ex.printStackTrace();
                }
            }
        });

        f.add(MainPanel);
        f.setVisible(true);
        f.setSize(500,400);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new ChatDemo();
    }
}