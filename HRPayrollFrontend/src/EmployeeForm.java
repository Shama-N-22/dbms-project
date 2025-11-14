import javax.swing.*;

public class EmployeeForm extends JFrame {

    JTextField id, name, dept, phone;

    public EmployeeForm() {
        setTitle("Employee Management");
        setSize(400, 350);
        setLayout(null);

        JLabel l1 = new JLabel("Emp ID:");
        l1.setBounds(30, 40, 120, 30);
        add(l1);

        id = new JTextField();
        id.setBounds(150, 40, 180, 30);
        add(id);

        JLabel l2 = new JLabel("Name:");
        l2.setBounds(30, 90, 120, 30);
        add(l2);

        name = new JTextField();
        name.setBounds(150, 90, 180, 30);
        add(name);

        JLabel l3 = new JLabel("Department:");
        l3.setBounds(30, 140, 120, 30);
        add(l3);

        dept = new JTextField();
        dept.setBounds(150, 140, 180, 30);
        add(dept);

        JLabel l4 = new JLabel("Phone:");
        l4.setBounds(30, 190, 120, 30);
        add(l4);

        phone = new JTextField();
        phone.setBounds(150, 190, 180, 30);
        add(phone);

        JButton addBtn = new JButton("Add");
        addBtn.setBounds(50, 250, 80, 30);
        addBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Employee Added (Frontend)");
        });
        add(addBtn);

        JButton updateBtn = new JButton("Update");
        updateBtn.setBounds(150, 250, 90, 30);
        updateBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Updated!");
        });
        add(updateBtn);

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(260, 250, 90, 30);
        deleteBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Deleted!");
        });
        add(deleteBtn);

        setVisible(true);
    }
}
