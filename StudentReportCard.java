
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class StudentReportCard extends JFrame {

    JTextField nameField, rollField;
    JTextField[] marksFields = new JTextField[5];
    JTextArea resultArea;

    ArrayList<Student> students = new ArrayList<>();

    String fileName = "ReportCards.txt";

    static class Student {
        String name, roll, grade;
        int total;
        double percentage, cgpa;
        int rank;

        Student(String name, String roll, int total,
                double percentage, String grade, double cgpa) {
            this.name = name;
            this.roll = roll;
            this.total = total;
            this.percentage = percentage;
            this.grade = grade;
            this.cgpa = cgpa;
        }
    }

    StudentReportCard() {

        setTitle("Student Report Card Management System");
        setSize(750, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        main.setBackground(new Color(240, 245, 250));

        JLabel title = new JLabel("STUDENT REPORT CARD SYSTEM",
                JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(25, 65, 110));

        main.add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(1, 2, 20, 10));
        center.setOpaque(false);

        // Student details panel
        JPanel inputPanel = new JPanel(new GridLayout(9, 2, 10, 15));
        inputPanel.setBorder(BorderFactory.createTitledBorder(
                "Enter Student Details"));
        inputPanel.setBackground(Color.WHITE);

        nameField = new JTextField();
        rollField = new JTextField();

        inputPanel.add(new JLabel("Student Name:"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Roll Number:"));
        inputPanel.add(rollField);

        String[] subjects = {
            "Java", "C++", "Mathematics",
            "Computer Networks", "DBMS"
        };

        for (int i = 0; i < 5; i++) {
            inputPanel.add(new JLabel(subjects[i] + " Marks:"));
            marksFields[i] = new JTextField();
            inputPanel.add(marksFields[i]);
        }

        center.add(inputPanel);

        // Result panel
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        resultArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(resultArea);
        scroll.setBorder(BorderFactory.createTitledBorder(
                "Student Report"));

        center.add(scroll);

        main.add(center, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 12, 10));
        buttonPanel.setOpaque(false);

        JButton calculateBtn = new JButton("Calculate Result");
        JButton saveBtn = new JButton("Save Report");
        JButton viewBtn = new JButton("View Saved Reports");
        JButton clearBtn = new JButton("Clear");

        buttonPanel.add(calculateBtn);
        buttonPanel.add(saveBtn);
        buttonPanel.add(viewBtn);
        buttonPanel.add(clearBtn);

        main.add(buttonPanel, BorderLayout.SOUTH);

        calculateBtn.addActionListener(e -> calculateResult(false));
        saveBtn.addActionListener(e -> calculateResult(true));
        viewBtn.addActionListener(e -> viewReports());
        clearBtn.addActionListener(e -> clearFields());

        add(main);
        setVisible(true);
    }

    String getGrade(double percentage) {
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B+";
        if (percentage >= 60) return "B";
        if (percentage >= 50) return "C";
        if (percentage >= 40) return "D";
        return "F";
    }

    void calculateResult(boolean save) {

        try {
            String name = nameField.getText().trim();
            String roll = rollField.getText().trim();

            if (name.isEmpty() || roll.isEmpty()) {
                throw new IllegalArgumentException(
                        "Please enter student name and roll number.");
            }

            int total = 0;
            boolean passed = true;

            for (JTextField field : marksFields) {
                String value = field.getText().trim();

                if (value.isEmpty()) {
                    throw new IllegalArgumentException(
                            "Please enter marks in all subjects.");
                }

                int marks = Integer.parseInt(value);

                if (marks < 0 || marks > 100) {
                    throw new IllegalArgumentException(
                            "Marks must be between 0 and 100.");
                }

                total += marks;

                if (marks < 35) {
                    passed = false;
                }
            }

            double percentage = total / 5.0;
            String grade = passed ? getGrade(percentage) : "F";
            double cgpa = passed
                    ? Math.min(10.0, percentage / 9.5) : 0.0;

            Student student = new Student(
                    name, roll, total, percentage, grade, cgpa);

            int rank = 1;

            for (Student s : students) {
                if (s.total > total) {
                    rank++;
                }
            }

            student.rank = rank;

            String report =
                    "\n========== STUDENT REPORT ==========\n" +
                    "Name       : " + name + "\n" +
                    "Roll No    : " + roll + "\n" +
                    "------------------------------------\n" +
                    "Total Marks: " + total + " / 500\n" +
                    "Percentage : " +
                    String.format("%.2f", percentage) + "%\n" +
                    "Grade      : " + grade + "\n" +
                    "CGPA       : " +
                    String.format("%.2f", cgpa) + "\n" +
                    "Result     : " +
                    (passed ? "PASS" : "FAIL") + "\n" +
                    "Class Rank : " + rank + "\n" +
                    "====================================\n";

            resultArea.setText(report);

            if (save) {
                students.add(student);

                try (BufferedWriter writer = new BufferedWriter(
                        new FileWriter(fileName, true))) {

                    writer.write(report);
                    writer.newLine();

                    JOptionPane.showMessageDialog(this,
                            "Report saved successfully!");

                } catch (IOException ex) {
                    students.remove(student);
                    JOptionPane.showMessageDialog(this,
                            "Error saving file: " + ex.getMessage());
                }
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid numeric marks.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    void viewReports() {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            resultArea.setText("");
            String line;

            while ((line = reader.readLine()) != null) {
                resultArea.append(line + "\n");
            }

        } catch (FileNotFoundException ex) {
            JOptionPane.showMessageDialog(this,
                    "No reports found. Save a report first.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error reading file: " + ex.getMessage());
        }
    }

    void clearFields() {
        nameField.setText("");
        rollField.setText("");

        for (JTextField field : marksFields) {
            field.setText("");
        }

        resultArea.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new StudentReportCard());
    }
}
