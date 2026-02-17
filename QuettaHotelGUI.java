import java.util.LinkedList;
import java.util.Queue;
import javax.swing.*;

public class QuettaHotelGUI {

    static Queue<Order> orderQueue = new LinkedList<>();
    static int orderCounter = 1;

    // Frames
    static JFrame mainFrame, counterFrame, chefFrame;

    public static void main(String[] args) {
        mainMenu();
    }

    // ===== MAIN MENU =====
    static void mainMenu() {
        mainFrame = new JFrame("Quetta Tea Hotel - Main Menu");
        mainFrame.setSize(400, 300);
        mainFrame.setLayout(null);

        JLabel title = new JLabel("☕ Quetta Tea Hotel ☕");
        title.setBounds(120, 20, 200, 30);

        JButton counterBtn = new JButton("Counter Login");
        counterBtn.setBounds(120, 70, 150, 30);

        JButton chefBtn = new JButton("Chef Login");
        chefBtn.setBounds(120, 110, 150, 30);

        JButton exitBtn = new JButton("Exit");
        exitBtn.setBounds(120, 150, 150, 30);

        mainFrame.add(title);
        mainFrame.add(counterBtn);
        mainFrame.add(chefBtn);
        mainFrame.add(exitBtn);

        mainFrame.setLocationRelativeTo(null);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setVisible(true);

        counterBtn.addActionListener(e -> {
            mainFrame.setVisible(false);
            counterMenu();
        });

        chefBtn.addActionListener(e -> {
            mainFrame.setVisible(false);
            chefMenu();
        });

        exitBtn.addActionListener(e -> System.exit(0));
    }

    // ===== COUNTER MENU =====
    static void counterMenu() {
        counterFrame = new JFrame("Counter Panel");
        counterFrame.setSize(400, 350);
        counterFrame.setLayout(null);

        JLabel l1 = new JLabel("Customer Name:");
        l1.setBounds(30, 30, 120, 25);
        JTextField nameField = new JTextField();
        nameField.setBounds(160, 30, 180, 25);

        JLabel l2 = new JLabel("Phone:");
        l2.setBounds(30, 70, 120, 25);
        JTextField phoneField = new JTextField();
        phoneField.setBounds(160, 70, 180, 25);

        JLabel l3 = new JLabel("Tea Cups:");
        l3.setBounds(30, 110, 120, 25);
        JTextField cupsField = new JTextField();
        cupsField.setBounds(160, 110, 180, 25);

        JButton addBtn = new JButton("Add Order");
        addBtn.setBounds(60, 170, 120, 30);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(200, 170, 120, 30);

        counterFrame.add(l1); counterFrame.add(nameField);
        counterFrame.add(l2); counterFrame.add(phoneField);
        counterFrame.add(l3); counterFrame.add(cupsField);
        counterFrame.add(addBtn); counterFrame.add(logoutBtn);

        counterFrame.setLocationRelativeTo(null);
        counterFrame.setVisible(true);

        addBtn.addActionListener(e -> {
            try {
                String name = nameField.getText();
                String phone = phoneField.getText();
                int cups = Integer.parseInt(cupsField.getText());

                // YOUR SAME LOGIC
                Order o = new Order(orderCounter++, name, phone, cups);
                orderQueue.add(o);

                JOptionPane.showMessageDialog(counterFrame,
                        "Order Added ✔\nOrder ID: " + o.orderId + "\nBill: " + o.totalBill + " PKR");

                nameField.setText("");
                phoneField.setText("");
                cupsField.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(counterFrame, "Invalid Input ❌");
            }
        });

        logoutBtn.addActionListener(e -> {
            counterFrame.dispose();
            mainFrame.setVisible(true);
        });
    }

    // ===== CHEF MENU =====
    static void chefMenu() {
        chefFrame = new JFrame("Chef Panel");
        chefFrame.setSize(400, 350);
        chefFrame.setLayout(null);

        JTextArea area = new JTextArea();
        area.setBounds(30, 30, 320, 200);

        JButton processBtn = new JButton("Process Order");
        processBtn.setBounds(60, 250, 130, 30);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(210, 250, 120, 30);

        chefFrame.add(area);
        chefFrame.add(processBtn);
        chefFrame.add(logoutBtn);

        chefFrame.setLocationRelativeTo(null);
        chefFrame.setVisible(true);

        processBtn.addActionListener(e -> {

            // YOUR SAME LOGIC
            if (orderQueue.isEmpty()) {
                area.setText("No orders available ❌");
            } else {
                Order o = orderQueue.poll();

                area.setText(
                        "Processing Order...\n\n" +
                        "Order ID: " + o.orderId + "\n" +
                        "Customer: " + o.name + "\n" +
                        "Tea Cups: " + o.cups + "\n" +
                        "Bill: " + o.totalBill + " PKR\n\n" +
                        "Order Completed ✔"
                );
            }
        });

        logoutBtn.addActionListener(e -> {
            chefFrame.dispose();
            mainFrame.setVisible(true);
        });
    }
}
