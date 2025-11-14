import javax.swing.*;

public class AttendanceForm extends JFrame {

    JTextField empId, date, status;

    public AttendanceForm() {
        setTitle("Attendance");
        setSize(380, 300);
        setLayout(null);

        JLabel l1 = new JLabel("Emp ID:");
        l1.setBounds(30, 40, 100, 30);
        add(l1);

        empId = new JTextField();
        empId.setBounds(140, 40, 180, 30);
        add(empId);

        JLabel l2 = new JLabel("Date:");
        l2.setBounds(30, 90, 100, 30);
        add(l2);

        date = new JTextField();
        date.setBounds(140, 90, 180, 30);
        add(date);

        JLabel l3 = new JLabel("Status:");
        l3.setBounds(30, 140, 100, 30);
        add(l3);

        status = new JTextField();
        status.setBounds(140, 140, 180, 30);
        add(status);

        JButton save = new JButton("Save");
        save.setBounds(140, 200, 100, 30);
        save.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Attendance Saved (Frontend)");
        });
        add(save);

        setVisible(true);
    }
}
