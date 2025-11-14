import javax.swing.*;

public class AppointmentForm extends JFrame {

    JTextField empId, date, purpose;

    public AppointmentForm() {
        setTitle("Appointment / Interview");
        setSize(400, 300);
        setLayout(null);

        JLabel l1 = new JLabel("Emp ID:");
        l1.setBounds(30, 40, 150, 30);
        add(l1);

        empId = new JTextField();
        empId.setBounds(150, 40, 180, 30);
        add(empId);

        JLabel l2 = new JLabel("Date:");
        l2.setBounds(30, 90, 150, 30);
        add(l2);

        date = new JTextField();
        date.setBounds(150, 90, 180, 30);
        add(date);

        JLabel l3 = new JLabel("Purpose:");
        l3.setBounds(30, 140, 150, 30);
        add(l3);

        purpose = new JTextField();
        purpose.setBounds(150, 140, 180, 30);
        add(purpose);

        JButton save = new JButton("Save");
        save.setBounds(150, 200, 120, 30);
        save.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Appointment Saved (Frontend)");
        });
        add(save);

        setVisible(true);
    }
}
