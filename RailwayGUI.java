import java.awt.*;
import java.util.*;
import javax.swing.*;

public class RailwayGUI {

    static ArrayList<String> tickets = new ArrayList<>();
    static int id = 1;
    static JTextArea area;

    public static void main(String[] args) {

        JFrame f = new JFrame("Railway System");
        f.setSize(400, 400);
        f.setLayout(new FlowLayout());
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField nameField = new JTextField(10);
        JTextField cancelField = new JTextField(5);

        JButton book = new JButton("Book");
        JButton cancel = new JButton("Cancel");
        JButton view = new JButton("View");

        area = new JTextArea(10, 30);
        area.setEditable(false);

        f.add(new JLabel("Name:"));
        f.add(nameField);
        f.add(book);

        f.add(new JLabel("Cancel ID:"));
        f.add(cancelField);
        f.add(cancel);

        f.add(view);
        f.add(new JScrollPane(area));

        // BOOK
        book.addActionListener(e -> {
            String name = nameField.getText();
            int seat = new Random().nextInt(100);

            tickets.add(id + "-" + name + "-Seat:" + seat);
            area.setText("Booked Ticket ID: " + id);
            id++;
        });

        // CANCEL
        cancel.addActionListener(e -> {
            String cid = cancelField.getText();
            tickets.removeIf(t -> t.startsWith(cid + "-"));
            area.setText("Cancelled (if existed)");
        });

        // VIEW
        view.addActionListener(e -> {
            String result = "";
            for (String t : tickets) {
                result += t + "\n";
            }
            area.setText(result);
        });

        f.setVisible(true);
    }
}