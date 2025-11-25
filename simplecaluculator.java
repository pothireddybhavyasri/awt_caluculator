import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class simplecaluculator extends JFrame implements ActionListener {

    JTextField display = new JTextField();
    double num1 = 0;
    String op = "";

    simplecaluculator() {
        setLayout(new BorderLayout());
        add(display, BorderLayout.NORTH);

        JPanel p = new JPanel(new GridLayout(4, 4));
        String btns[] = { "7", "8", "9", "/", "4", "5", "6", "*",
                "1", "2", "3", "-", "0", ".", "=", "+" };

        for (String b : btns) {
            JButton bt = new JButton(b);
            bt.addActionListener(this);
            p.add(bt);
        }

        add(p);
        setSize(250, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();

        if ("+-*/".contains(s)) {
            num1 = Double.parseDouble(display.getText());
            op = s;
            display.setText("");
        } else if (s.equals("=")) {
            double num2 = Double.parseDouble(display.getText());
            double result = 0;

            if (op.equals("/") && num2 == 0) {
                JOptionPane.showMessageDialog(this, "Division by zero not allowed");
                return;
            }

            switch (op) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    result = num1 / num2;
                    break;
            }

            display.setText("" + result);
        } else {
            display.setText(display.getText() + s);
        }
    }

    public static void main(String[] args) {
        new simplecaluculator().setVisible(true);
    }
}
