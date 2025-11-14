import javax.swing.*;

public class LoginPage extends JFrame {

    JTextField username;
    JPasswordField password;

    public LoginPage() {
        setTitle("HR & Payroll Login");
        setSize(350, 220);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(40, 40, 100, 30);
        add(userLabel);

        username = new JTextField();
        username.setBounds(130, 40, 150, 30);
        add(username);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(40, 80, 100, 30);
        add(passLabel);

        password = new JPasswordField();
        password.setBounds(130, 80, 150, 30);
        add(password);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(120, 130, 100, 30);
        loginBtn.addActionListener(e -> {
            new MainMenu();
            dispose();
        });

        add(loginBtn);
        setVisible(true);
    }
}
