import javax.swing.*;

public class SalaryForm extends JFrame {

    JTextField empId, basic, hra, bonus;

    public SalaryForm() {
        setTitle("Salary Management");
        setSize(400, 330);
        setLayout(null);

        JLabel l1 = new JLabel("Emp ID:");
        l1.setBounds(30, 40, 150, 30);
        add(l1);

        empId = new JTextField();
        empId.setBounds(150, 40, 180, 30);
        add(empId);

        JLabel l2 = new JLabel("Basic Pay:");
        l2.setBounds(30, 90, 150, 30);
        add(l2);

        basic = new JTextField();
        basic.setBounds(150, 90, 180, 30);
        add(basic);

        JLabel l3 = new JLabel("HRA:");
        l3.setBounds(30, 140, 150, 30);
        add(l3);

        hra = new JTextField();
        hra.setBounds(150, 140, 180, 30);
        add(hra);

        JLabel l4 = new JLabel("Bonus:");
        l4.setBounds(30, 190, 150, 30);
        add(l4);

        bonus = new JTextField();
        bonus.setBounds(150, 190, 180, 30);
        add(bonus);

        JButton calc = new JButton("Save Salary");
        calc.setBounds(150, 240, 120, 30);
        calc.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Salary Saved (Frontend)");
        });
        add(calc);

        setVisible(true);
    }
}
