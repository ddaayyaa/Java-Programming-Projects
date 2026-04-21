import java.awt.*;
import java.util.*;
import javax.swing.*;

class Book {
    String name;
    boolean issued;

    Book(String name) {
        this.name = name;
        this.issued = false;
    }
}

public class LibraryGUI {
    static HashMap<Integer, Book> map = new HashMap<>();
    static int id = 1;
    static JTextArea area;

    public static void main(String[] args) {
        JFrame f = new JFrame("Library");
        f.setSize(400, 450);
        f.setLayout(new FlowLayout());

        JTextField bookName = new JTextField(10);
        JTextField bookId = new JTextField(5);

        JButton add = new JButton("Add");
        JButton issue = new JButton("Issue");
        JButton ret = new JButton("Return");
        JButton view = new JButton("View All"); // NEW BUTTON

        area = new JTextArea(12, 30);

        f.add(new JLabel("Book:"));
        f.add(bookName);
        f.add(add);

        f.add(new JLabel("ID:"));
        f.add(bookId);
        f.add(issue);
        f.add(ret);

        f.add(view); // ADD TO FRAME
        f.add(area);

        // ADD BOOK
        add.addActionListener(e -> {
            map.put(id, new Book(bookName.getText()));
            area.setText("Added ID: " + id);
            id++;
        });

        // ISSUE BOOK
        issue.addActionListener(e -> {
            try {
                int bid = Integer.parseInt(bookId.getText());
                if (map.containsKey(bid) && !map.get(bid).issued) {
                    map.get(bid).issued = true;
                    area.setText("Book Issued");
                } else {
                    area.setText("Not Available");
                }
            } catch (Exception ex) {
                area.setText("Invalid ID");
            }
        });

        // RETURN BOOK
        ret.addActionListener(e -> {
            try {
                int bid = Integer.parseInt(bookId.getText());
                if (map.containsKey(bid)) {
                    map.get(bid).issued = false;
                    area.setText("Book Returned");
                } else {
                    area.setText("Book Not Found");
                }
            } catch (Exception ex) {
                area.setText("Invalid ID");
            }
        });

        // VIEW ALL BOOKS (NEW FEATURE)
        view.addActionListener(e -> {
            if (map.isEmpty()) {
                area.setText("No Books Available");
                return;
            }

            StringBuilder sb = new StringBuilder();
            for (Map.Entry<Integer, Book> entry : map.entrySet()) {
                int key = entry.getKey();
                Book b = entry.getValue();

                sb.append("ID: ").append(key)
                  .append(", Name: ").append(b.name)
                  .append(", Status: ")
                  .append(b.issued ? "Issued" : "Available")
                  .append("\n");
            }

            area.setText(sb.toString());
        });

        f.setVisible(true);
    }
}