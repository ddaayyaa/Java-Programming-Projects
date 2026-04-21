import java.awt.*;
import java.util.*;
import javax.swing.*;

public class StudentGUI {

    static ArrayList<String> students = new ArrayList<>();
    static JTextArea area;

    public static void main(String[] args) {

        JFrame f = new JFrame("Student Management");
        f.setSize(400, 400);
        f.setLayout(new FlowLayout());
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField idField = new JTextField(5);
        JTextField nameField = new JTextField(10);

        JButton add = new JButton("Add");
        JButton delete = new JButton("Delete");
        JButton search = new JButton("Search");
        JButton sort = new JButton("Sort");

        area = new JTextArea(10, 30);
        area.setEditable(false);

        f.add(new JLabel("ID:"));
        f.add(idField);
        f.add(new JLabel("Name:"));
        f.add(nameField);
        f.add(add);
        f.add(delete);
        f.add(search);
        f.add(sort);
        f.add(new JScrollPane(area));

        // ADD
        add.addActionListener(e -> {
            String id = idField.getText();
            String name = nameField.getText();
            students.add(id + "-" + name);
            area.setText("Added Successfully");
        });

        // DELETE
        delete.addActionListener(e -> {
            String id = idField.getText();
            students.removeIf(s -> s.startsWith(id + "-"));
            area.setText("Deleted (if existed)");
        });

        // SEARCH
        search.addActionListener(e -> {
            String id = idField.getText();
            for (String s : students) {
                if (s.startsWith(id + "-")) {
                    area.setText("Found: " + s);
                    return;
                }
            }
            area.setText("Not Found");
        });

        // SORT
        sort.addActionListener(e -> {
            Collections.sort(students);
            String result = "";
            for (String s : students) {
                result += s + "\n";
            }
            area.setText(result);
        });

        f.setVisible(true);
    }
}