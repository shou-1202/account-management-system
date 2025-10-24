import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Account {
    String username;
    String password;

    Account(String username, String password) {
        this.username = username;
        this.password = password;
    }
}

public class AccountManagementSystem extends JFrame implements ActionListener {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton createBtn, loginBtn, deleteBtn;
    private JTextArea displayArea;
    private ArrayList<Account> accounts;

    public AccountManagementSystem() {
        setTitle("Account Management System");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        accounts = new ArrayList<>();

        // Panels for layout
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        JLabel userLabel = new JLabel("Username:");
        JLabel passLabel = new JLabel("Password:");

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        createBtn = new JButton("Create Account");
        loginBtn = new JButton("Login");
        deleteBtn = new JButton("Delete Account");

        inputPanel.add(userLabel);
        inputPanel.add(usernameField);
        inputPanel.add(passLabel);
        inputPanel.add(passwordField);
        inputPanel.add(createBtn);
        inputPanel.add(loginBtn);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setBorder(BorderFactory.createTitledBorder("Account Info"));

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(deleteBtn);

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        createBtn.addActionListener(this);
        loginBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String user = usernameField.getText();
        String pass = new String(passwordField.getPassword());

        if (e.getSource() == createBtn) {
            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter all fields!");
                return;
            }
            accounts.add(new Account(user, pass));
            displayArea.append("Account created: " + user + "\n");
            clearFields();

        } else if (e.getSource() == loginBtn) {
            boolean found = false;
            for (Account a : accounts) {
                if (a.username.equals(user) && a.password.equals(pass)) {
                    found = true;
                    break;
                }
            }
            if (found)
                JOptionPane.showMessageDialog(this, "Login Successful!");
            else
                JOptionPane.showMessageDialog(this, "Invalid username or password!");

        } else if (e.getSource() == deleteBtn) {
            accounts.removeIf(a -> a.username.equals(user));
            displayArea.append("Deleted account: " + user + "\n");
            clearFields();
        }
    }

    private void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AccountManagementSystem().setVisible(true));
    }
}
