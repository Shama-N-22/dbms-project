import javax.swing.*;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("HR & Payroll Dashboard");
        setSize(450, 400);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton empBtn = new JButton("Employee Management");
        empBtn.setBounds(120, 40, 200, 40);
        empBtn.addActionListener(e -> new EmployeeForm());
        add(empBtn);

        JButton attBtn = new JButton("Attendance");
        attBtn.setBounds(120, 100, 200, 40);
        attBtn.addActionListener(e -> new AttendanceForm());
        add(attBtn);

        JButton resumeBtn = new JButton("Resume Management");
        resumeBtn.setBounds(120, 160, 200, 40);
        resumeBtn.addActionListener(e -> new ResumeForm());
        add(resumeBtn);

        JButton salaryBtn = new JButton("Salary Details");
        salaryBtn.setBounds(120, 220, 200, 40);
        salaryBtn.addActionListener(e -> new SalaryForm());
        add(salaryBtn);

        JButton appBtn = new JButton("Appointments");
        appBtn.setBounds(120, 280, 200, 40);
        appBtn.addActionListener(e -> new AppointmentForm());
        add(appBtn);

        setVisible(true);
    }
}
