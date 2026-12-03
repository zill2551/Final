@@ -0,0 +1,289 @@
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
//sliding hat
import javax.swing.Timer;

public class CoffeeShopGUI extends JFrame {

    private JComboBox<String> menuBox;
    private JTextArea receiptArea;
    private JLabel totalLabel;
    private JLabel lablanceLabel;

    private ArrayList<OrderItem> orders = new ArrayList<>();
    private double total = 0;
    private final double TAX_RATE = 0.07;

    public CoffeeShopGUI() {

        setTitle("--Café Leblanc--");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(224, 205, 174));
        setLayout(new BorderLayout());
        JLabel titleLabel = new JLabel("Café Leblanc");
        titleLabel.setFont(new Font("Arial Black", Font.BOLD, 28));
        titleLabel.setForeground(new Color(61, 43, 31));
        JLabel slogan = new JLabel("The Finest coffee and curry in Tokyo");
        slogan.setFont(new Font("Arial", Font.ITALIC, 12));
        slogan.setForeground(new Color(61, 43, 31));
        String[] menu = {
                "Leblanc House Coffee - $3.50",
                "Cafe Latte - $5.00",
                "Cappuccino - $5.50",
                "Milk Coffee - $4.50",
                "Curry Set - $7.50",
                "Coffee & Curry Combo - $10.00",
                "Chocolate Cake - $4.00"
        };

        menuBox = new JComboBox<>(menu);
        menuBox.setBackground(new Color(245, 239, 230));
        menuBox.setForeground(new Color(61, 43, 31));

        JButton addButton = new JButton("Add Item");
        JButton receiptButton = new JButton("Showtime!");
        JButton saveButton = new JButton("Save Order");
        JButton loadButton = new JButton("Load Orders");

        addButton.setBackground(new Color(61, 43, 31));
        addButton.setForeground(Color.WHITE);

        receiptButton.setBackground(new Color(124, 86, 58));
        receiptButton.setForeground(Color.WHITE);

        saveButton.setBackground(new Color(163, 116, 79));
        saveButton.setForeground(Color.WHITE);

        loadButton.setBackground(new Color(196, 164, 132));
        loadButton.setForeground(Color.WHITE);

        addButton.setFocusPainted(false);
        receiptButton.setFocusPainted(false);
        saveButton.setFocusPainted(false);
        loadButton.setFocusPainted(false);

        receiptArea = new JTextArea();
        receiptArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        receiptArea.setBackground(new Color(245, 239, 230));
        receiptArea.setForeground(new Color(61, 43, 31));

        JScrollPane scrollPane = new JScrollPane(receiptArea);
        totalLabel = new JLabel("Total: $0.00");
        totalLabel.setFont(new Font("Arial Black", Font.BOLD, 18));
        totalLabel.setForeground(new Color(61, 43, 31));

        //joker image

        lablanceLabel = new JLabel();

        try {

            ImageIcon icon = new ImageIcon("lablance.png");
            Image image = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
            lablanceLabel.setIcon(new ImageIcon(image));
        } catch (Exception e) {
            lablanceLabel.setText("meow");
        }

        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(224, 205, 174));
        topPanel.add(titleLabel);
        topPanel.add(slogan);
        topPanel.add(menuBox);
        topPanel.add(addButton);
        topPanel.add(receiptButton);
        topPanel.add(saveButton);
        topPanel.add(loadButton);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(224, 205, 174));
//sliding hat
        bottomPanel.setPreferredSize(
                new Dimension(750, 100));

        bottomPanel.setBackground(
                new Color(224, 205, 174));

        lablanceLabel.setBounds(
                0,
                10,
                80,
                80);

        totalLabel.setBounds(
                300,
                25,
                250,
                40);

        //sliding hat
        bottomPanel.add(lablanceLabel);
        bottomPanel.add(totalLabel);




        addButton.addActionListener(e -> addItem());
        receiptButton.addActionListener(e -> {
            generateReceipt();
            animateJoker();
        });

        saveButton.addActionListener(e -> saveOrders());
        loadButton.addActionListener(e -> loadOrders());

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void addItem(){
        String selected = (String) menuBox.getSelectedItem();
        String[] parts = selected.split(" - \\$");
        String name = parts[0].trim();
        double price = Double.parseDouble(parts[1]);
        OrderItem item = new OrderItem(name, price);
        orders.add(item);
        total += price;
        totalLabel.setText(String.format("Total: $%.2f", total));
        receiptArea.append(
                name+ "   $"+String.format("%.2f", price)+ "\n"
        );
    }

    private void generateReceipt() {
        double tax = total*TAX_RATE;
        double finalTotal = total+tax;
        receiptArea.append(
                "\n===================================\n");

        receiptArea.append(
                "Tax: $" +
                        String.format("%.2f", tax)
                        + "\n");

        receiptArea.append(
                "Final Total: $" +
                        String.format("%.2f", finalTotal)
                        + "\n");

        receiptArea.append(
                "===================================\n");

    }

    private void animateJoker() {
//sliding hat

        Timer timer =
                new Timer(10, null);

        timer.addActionListener(e -> {

            int x =
                    lablanceLabel.getX();

            if (x < 650) {

                lablanceLabel.setLocation(
                        x + 20,
                        lablanceLabel.getY());

            } else {

                timer.stop();
                JOptionPane.showMessageDialog(
                        this,
                        "🃏 SHOWTIME!\nReceipt Generated!");
            }
        });

        timer.start();
    }
                //sliding hat
    private void saveOrders() {

        try {

            PrintWriter writer =
                    new PrintWriter(
                            new FileWriter("orders.txt"));

            for (OrderItem item : orders) {

                writer.println(
                        item.getName()
                                + ","
                                + item.getPrice());
            }

            writer.close();

            JOptionPane.showMessageDialog(
                    this,
                    "Orders Saved Successfully!");
        }

        catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error Saving File.");
        }
    }
private void loadOrders(){
        try{
            receiptArea.setText( "===== CAFE LEBLANC =====\n\n");
            total = 0;
            orders.clear();

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader("orders.txt"));

            String line;

            while ((line =
                    reader.readLine()) != null) {

                String[] parts =
                        line.split(",");

                double price = Double.parseDouble(parts[1]);
                orders.add(new OrderItem(parts[0], price));
                total+=price;
                receiptArea.append(
                        parts[0]
                                + "    $"
                                + parts[1]
                                + "\n");
            }
totalLabel.setText(String.format("Total: $%.2f", total));
            reader.close();

            JOptionPane.showMessageDialog(
                    this,
                    "Orders Loaded Successfully!");
        }

        catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "No saved orders found.");
        }
}

    public static void main(String[] args) {

        new CoffeeShopGUI();
}

}
