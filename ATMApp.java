import javax.swing.*;
import java.awt.event.*;

public class ATMApp {
    static int balance = 5000;  // initial balance

    public static void main(String[] args) {
        JFrame f = new JFrame("💳 Simple ATM");

        JLabel l = new JLabel("Enter PIN:");
        JPasswordField pf = new JPasswordField();
        JButton login = new JButton("Login");
        JLabel msg = new JLabel();

        l.setBounds(50,50,100,30);
        pf.setBounds(150,50,100,30);
        login.setBounds(100,100,80,30);
        msg.setBounds(50,150,250,30);

        f.add(l); f.add(pf); f.add(login); f.add(msg);
        f.setSize(350,300); f.setLayout(null); f.setVisible(true);

        login.addActionListener(e -> {
            String pin = new String(pf.getPassword());
            if(pin.equals("1234")) {
                showMenu(f, msg);
            } else msg.setText("❌ Wrong PIN!");
        });
    }

    static void showMenu(JFrame f, JLabel msg) {
        JButton bal = new JButton("Check Balance");
        JButton dep = new JButton("Deposit ₹1000");
        JButton wit = new JButton("Withdraw ₹500");
        JButton exit = new JButton("Exit");

        bal.setBounds(50,200,150,30);
        dep.setBounds(50,240,150,30);
        wit.setBounds(50,280,150,30);
        exit.setBounds(50,320,150,30);

        f.add(bal); f.add(dep); f.add(wit); f.add(exit);

        bal.addActionListener(e -> msg.setText("💰 Balance: ₹" + balance));
        dep.addActionListener(e -> { balance += 1000; msg.setText("✅ Deposited ₹1000"); });
        wit.addActionListener(e -> {
            if(balance >= 500) { balance -= 500; msg.setText("💸 Withdrawn ₹500"); }
            else msg.setText("⚠️ Insufficient Balance!");
        });
        exit.addActionListener(e -> System.exit(0));
        f.repaint();
    }
}