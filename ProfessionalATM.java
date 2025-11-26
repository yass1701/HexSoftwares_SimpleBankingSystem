import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Random;

public class ProfessionalATM extends JFrame {

    // "Database" to store accounts
    private static HashMap<String, Account> bankData = new HashMap<>();
    private static Account currentUser;

    // UI Components
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);

    public ProfessionalATM() {
        // Window Setup
        setTitle("Hex Softwares - Professional Banking System");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        setResizable(false);

        // Add Screens
        mainPanel.add(createLoginScreen(), "LOGIN");
        mainPanel.add(createSignupScreen(), "SIGNUP");
        mainPanel.add(createDashboardScreen(), "DASHBOARD");

        add(mainPanel);
        setVisible(true);
    }

    // --- 1. LOGIN SCREEN ---
    private JPanel createLoginScreen() {
        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(30, 30, 30)); // Dark Theme

        JLabel title = new JLabel("HEX BANK ATM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(200, 30, 200, 30);
        panel.add(title);

        JLabel cardLabel = new JLabel("Card Number:");
        cardLabel.setForeground(Color.LIGHT_GRAY);
        cardLabel.setBounds(150, 100, 100, 25);
        panel.add(cardLabel);

        JTextField cardField = new JTextField();
        cardField.setBounds(250, 100, 150, 25);
        panel.add(cardField);

        JLabel pinLabel = new JLabel("PIN:");
        pinLabel.setForeground(Color.LIGHT_GRAY);
        pinLabel.setBounds(150, 140, 100, 25);
        panel.add(pinLabel);

        JPasswordField pinField = new JPasswordField();
        pinField.setBounds(250, 140, 150, 25);
        panel.add(pinField);

        JButton loginBtn = new JButton("SIGN IN");
        loginBtn.setBackground(new Color(0, 123, 255));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setBounds(180, 200, 100, 30);
        panel.add(loginBtn);

        JButton signupBtn = new JButton("SIGN UP");
        signupBtn.setBackground(new Color(40, 167, 69));
        signupBtn.setForeground(Color.WHITE);
        signupBtn.setBounds(300, 200, 100, 30);
        panel.add(signupBtn);

        // Actions
        signupBtn.addActionListener(e -> cardLayout.show(mainPanel, "SIGNUP"));

        loginBtn.addActionListener(e -> {
            String cardNum = cardField.getText();
            String pin = new String(pinField.getPassword());

            if (bankData.containsKey(cardNum)) {
                if (bankData.get(cardNum).pin.equals(pin)) {
                    currentUser = bankData.get(cardNum);
                    updateDashboard(currentUser); // Refresh data
                    cardLayout.show(mainPanel, "DASHBOARD");
                    cardField.setText("");
                    pinField.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Incorrect PIN");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Card Number not found. Please Sign Up.");
            }
        });

        return panel;
    }

    // --- 2. SIGNUP SCREEN ---
    private JPanel createSignupScreen() {
        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel("APPLICATION FORM");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(200, 20, 250, 30);
        panel.add(title);

        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setBounds(150, 80, 100, 25);
        panel.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(250, 80, 150, 25);
        panel.add(nameField);

        JLabel pinLabel = new JLabel("Set 4-Digit PIN:");
        pinLabel.setBounds(150, 120, 100, 25);
        panel.add(pinLabel);

        JPasswordField pinField = new JPasswordField();
        pinField.setBounds(250, 120, 150, 25);
        panel.add(pinField);

        JButton createBtn = new JButton("CREATE ACCOUNT");
        createBtn.setBackground(Color.BLACK);
        createBtn.setForeground(Color.WHITE);
        createBtn.setBounds(200, 180, 200, 30);
        panel.add(createBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(10, 10, 70, 20);
        panel.add(backBtn);

        // Actions
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "LOGIN"));

        createBtn.addActionListener(e -> {
            String name = nameField.getText();
            String pin = new String(pinField.getPassword());

            if (!name.isEmpty() && pin.length() == 4) {
                // Generate a simple 6-digit Card Number
                Random rand = new Random();
                int number = rand.nextInt(900000) + 100000; 
                String cardNum = String.valueOf(number);

                Account newAcc = new Account(name, cardNum, pin);
                bankData.put(cardNum, newAcc);

                JOptionPane.showMessageDialog(this, "Account Created!\nCard Number: " + cardNum + "\n(Save this number to Login!)");
                nameField.setText("");
                pinField.setText("");
                cardLayout.show(mainPanel, "LOGIN");
            } else {
                JOptionPane.showMessageDialog(this, "Please enter Name and a 4-Digit PIN.");
            }
        });

        return panel;
    }

    // --- 3. DASHBOARD (ATM INTERFACE) ---
    private JLabel balanceLabel; 
    private JLabel welcomeLabel;

    private JPanel createDashboardScreen() {
        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(0, 51, 102)); // ATM Blue

        welcomeLabel = new JLabel("Welcome User");
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        welcomeLabel.setBounds(20, 20, 300, 30);
        panel.add(welcomeLabel);

        balanceLabel = new JLabel("Balance: \u20B90.0"); // Unicode for Rupee
        balanceLabel.setForeground(Color.YELLOW);
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 16));
        balanceLabel.setBounds(400, 20, 200, 30);
        panel.add(balanceLabel);

        // Buttons
        JButton depositBtn = createATMButton("DEPOSIT", 50, 80, panel);
        JButton withdrawBtn = createATMButton("WITHDRAW", 350, 80, panel);
        JButton fastCashBtn = createATMButton("FAST CASH (\u20B9100)", 50, 150, panel);
        JButton miniStmtBtn = createATMButton("MINI STATEMENT", 350, 150, panel);
        
        JButton logoutBtn = new JButton("LOGOUT");
        logoutBtn.setBounds(250, 250, 100, 30);
        logoutBtn.setBackground(Color.RED);
        logoutBtn.setForeground(Color.WHITE);
        panel.add(logoutBtn);

        // Logic
        logoutBtn.addActionListener(e -> {
            currentUser = null;
            cardLayout.show(mainPanel, "LOGIN");
        });

        depositBtn.addActionListener(e -> {
            String amountStr = JOptionPane.showInputDialog(this, "Enter Amount to Deposit:");
            if (amountStr != null) {
                try {
                    double amount = Double.parseDouble(amountStr);
                    // NEW: Check for negative numbers
                    if (amount > 0) {
                        currentUser.balance += amount;
                        currentUser.history += "Deposited: \u20B9" + amount + "\n";
                        updateDashboard(currentUser);
                        JOptionPane.showMessageDialog(this, "Success!");
                    } else {
                        JOptionPane.showMessageDialog(this, "Amount must be positive!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid Amount (Numbers Only)");
                }
            }
        });

        withdrawBtn.addActionListener(e -> {
            String amountStr = JOptionPane.showInputDialog(this, "Enter Amount to Withdraw:");
            if (amountStr != null) {
                try {
                    double amount = Double.parseDouble(amountStr);
                    // NEW: Check for negative numbers
                    if (amount <= 0) {
                        JOptionPane.showMessageDialog(this, "Amount must be positive!");
                    } else if (currentUser.balance >= amount) { // ERROR HANDLING: Check Balance
                        currentUser.balance -= amount;
                        currentUser.history += "Withdrew: \u20B9" + amount + "\n";
                        updateDashboard(currentUser);
                        JOptionPane.showMessageDialog(this, "Please collect your cash.");
                    } else {
                        JOptionPane.showMessageDialog(this, "Insufficient Balance!"); // ERROR MESSAGE
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid Amount (Numbers Only)");
                }
            }
        });

        fastCashBtn.addActionListener(e -> {
            if (currentUser.balance >= 100) { // ERROR HANDLING: Check Balance
                currentUser.balance -= 100;
                currentUser.history += "Fast Cash: \u20B9100\n";
                updateDashboard(currentUser);
                JOptionPane.showMessageDialog(this, "Withdrawn \u20B9100");
            } else {
                JOptionPane.showMessageDialog(this, "Insufficient Balance!"); // ERROR MESSAGE
            }
        });

        miniStmtBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "--- Mini Statement ---\n" + currentUser.history);
        });

        return panel;
    }

    private JButton createATMButton(String text, int x, int y, JPanel p) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 180, 40);
        btn.setBackground(Color.WHITE);
        p.add(btn);
        return btn;
    }

    private void updateDashboard(Account user) {
        if (user != null) {
            welcomeLabel.setText("Welcome, " + user.name);
            balanceLabel.setText("Balance: \u20B9" + user.balance);
        }
    }

    public static void main(String[] args) {
        new ProfessionalATM();
    }
}

// Data Class
class Account {
    String name;
    String cardNum;
    String pin;
    double balance;
    String history;

    public Account(String n, String c, String p) {
        this.name = n;
        this.cardNum = c;
        this.pin = p;
        this.balance = 0.0;
        this.history = "";
    }
}