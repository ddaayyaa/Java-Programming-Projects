import java.awt.*;
import java.util.*;
import javax.swing.*;

public class SocialGUI {

    static HashMap<String, String> graph = new HashMap<>();
    static JTextArea area;

    public static void main(String[] args) {

        JFrame f = new JFrame("Social Network");
        f.setSize(400, 400);
        f.setLayout(new FlowLayout());
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField user1 = new JTextField(8);
        JTextField user2 = new JTextField(8);

        JButton addUser = new JButton("Add User");
        JButton addFriend = new JButton("Add Friend");
        JButton show = new JButton("Show");

        area = new JTextArea(10, 30);
        area.setEditable(false);

        f.add(new JLabel("User1:"));
        f.add(user1);
        f.add(addUser);

        f.add(new JLabel("User2:"));
        f.add(user2);
        f.add(addFriend);

        f.add(show);
        f.add(new JScrollPane(area));

        // ADD USER
        addUser.addActionListener(e -> {
            String u = user1.getText();
            graph.putIfAbsent(u, "");
            area.setText("User Added");
        });

        // ADD FRIEND
        addFriend.addActionListener(e -> {
            String u1 = user1.getText();
            String u2 = user2.getText();

            graph.putIfAbsent(u1, "");
            graph.putIfAbsent(u2, "");

            graph.put(u1, graph.get(u1) + u2 + " ");
            graph.put(u2, graph.get(u2) + u1 + " ");

            area.setText("Friend Added");
        });

        // SHOW GRAPH
        show.addActionListener(e -> {
            String result = "";
            for (String key : graph.keySet()) {
                result += key + " -> " + graph.get(key) + "\n";
            }
            area.setText(result);
        });

        f.setVisible(true);
    }
}