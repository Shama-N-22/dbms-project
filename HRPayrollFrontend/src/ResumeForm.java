import javax.swing.*;

public class ResumeForm extends JFrame {

    JTextField empId, name, skills, experience;
    JTextArea summary;

    public ResumeForm() {
        setTitle("Resume Management");
        setSize(450, 450);
        setLayout(null);

        JLabel l1 = new JLabel("Employee ID:");
        l1.setBounds(30, 30, 150, 30);
        add(l1);

        empId = new JTextField();
        empId.setBounds(180, 30, 200, 30);
        add(empId);

        JLabel l2 = new JLabel("Name:");
        l2.setBounds(30, 80, 150, 30);
        add(l2);

        name = new JTextField();
        name.setBounds(180, 80, 200, 30);
        add(name);

        JLabel l3 = new JLabel("Skills:");
        l3.setBounds(30, 130, 150, 30);
        add(l3);

        skills = new JTextField();
        skills.setBounds(180, 130, 200, 30);
        add(skills);

        JLabel l4 = new JLabel("Experience (yrs):");
        l4.setBounds(30, 180, 150, 30);
        add(l4);

        experience = new JTextField();
        experience.setBounds(180, 180, 200, 30);
        add(experience);

        JLabel l5 = new JLabel("Summary:");
        l5.setBounds(30, 230, 150, 30);
        add(l5);

        summary = new JTextArea();
        summary.setBounds(180, 230, 200, 100);
        add(summary);

        JButton save = new JButton("Save Resume");
        save.setBounds(150, 350, 150, 35);
        save.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Resume Saved (Frontend)");
        });
        add(save);

        setVisible(true);
    }
}
