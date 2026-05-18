package GUI;

import Interfaces.AddService;
import Interfaces.DivideService;
import Interfaces.MultiplyService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatorGUI extends JFrame implements ActionListener {

    JTextField t1, t2, result;

    JButton addBtn, mulBtn, divBtn, clearBtn;

    Font labelFont = new Font("Arial", Font.BOLD, 16);
    Font fieldFont = new Font("Arial", Font.PLAIN, 16);
    Font buttonFont = new Font("Arial", Font.BOLD, 15);

    public CalculatorGUI() {

        setTitle("Distributed Calculator Using RMI");

        setSize(500, 350);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 248, 255));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Heading
        JLabel heading = new JLabel("Distributed Calculator Using RMI");
        heading.setFont(new Font("Verdana", Font.BOLD, 22));
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setForeground(new Color(25, 25, 112));

        mainPanel.add(heading, BorderLayout.NORTH);

        // Center Panel
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(4, 2, 15, 15));
        centerPanel.setBackground(new Color(240, 248, 255));

        JLabel l1 = new JLabel("First Number:");
        JLabel l2 = new JLabel("Second Number:");
        JLabel l3 = new JLabel("Result:");

        l1.setFont(labelFont);
        l2.setFont(labelFont);
        l3.setFont(labelFont);

        t1 = new JTextField();
        t2 = new JTextField();
        result = new JTextField();

        t1.setFont(fieldFont);
        t2.setFont(fieldFont);
        result.setFont(fieldFont);

        result.setEditable(false);
        result.setBackground(Color.WHITE);

        centerPanel.add(l1);
        centerPanel.add(t1);

        centerPanel.add(l2);
        centerPanel.add(t2);

        centerPanel.add(l3);
        centerPanel.add(result);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 4, 15, 15));
        buttonPanel.setBackground(new Color(240, 248, 255));

        addBtn = createButton("Add", new Color(46, 204, 113));
        mulBtn = createButton("Multiply", new Color(52, 152, 219));
        divBtn = createButton("Divide", new Color(231, 76, 60));
        clearBtn = createButton("Clear", new Color(241, 196, 15));

        addBtn.addActionListener(this);
        mulBtn.addActionListener(this);
        divBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        buttonPanel.add(addBtn);
        buttonPanel.add(mulBtn);
        buttonPanel.add(divBtn);
        buttonPanel.add(clearBtn);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        setVisible(true);
    }

    // Custom Button Method
    public JButton createButton(String text, Color color) {

        JButton btn = new JButton(text);

        btn.setFont(buttonFont);

        btn.setBackground(color);

        btn.setForeground(Color.WHITE);

        btn.setFocusPainted(false);

        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            if (e.getSource() == clearBtn) {

                t1.setText("");
                t2.setText("");
                result.setText("");

                return;
            }

            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());

            // ADD
            if (e.getSource() == addBtn) {

                Registry registry =
                        LocateRegistry.getRegistry("localhost", 1099);

                AddService stub =
                        (AddService) registry.lookup("AddService");

                int res = stub.add(a, b);

                result.setText(String.valueOf(res));
            }

            // MULTIPLY
            else if (e.getSource() == mulBtn) {

                Registry registry =
                        LocateRegistry.getRegistry("localhost", 1100);

                MultiplyService stub =
                        (MultiplyService) registry.lookup("MultiplyService");

                int res = stub.multiply(a, b);

                result.setText(String.valueOf(res));
            }

            // DIVIDE
            else if (e.getSource() == divBtn) {

                if (b == 0) {

                    JOptionPane.showMessageDialog(this,
                            "Cannot divide by zero!");

                    return;
                }

                Registry registry =
                        LocateRegistry.getRegistry("localhost", 1101);

                DivideService stub =
                        (DivideService) registry.lookup("DivideService");

                double res = stub.divide(a, b);

                result.setText(String.format("%.2f", res));
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter valid numbers!");

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    ex.getMessage());
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new CalculatorGUI());
    }
}