import java.awt.*;
import java.util.*;
import javax.swing.*;

public class UndoRedoGUI {

    static Stack<String> undo = new Stack<>();
    static Stack<String> redo = new Stack<>();

    public static void main(String[] args) {

        JFrame f = new JFrame("Undo Redo Editor");
        f.setSize(400, 300);
        f.setLayout(new FlowLayout());
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextArea area = new JTextArea(10, 30);

        JButton save = new JButton("Save State");
        JButton undoBtn = new JButton("Undo");
        JButton redoBtn = new JButton("Redo");

        f.add(new JScrollPane(area));
        f.add(save);
        f.add(undoBtn);
        f.add(redoBtn);

        // SAVE STATE (instead of type button)
        save.addActionListener(e -> {
            undo.push(area.getText());
            redo.clear();
        });

        // UNDO
        undoBtn.addActionListener(e -> {
            if (!undo.isEmpty()) {
                redo.push(area.getText());
                area.setText(undo.pop());
            } else {
                area.setText("Nothing to Undo");
            }
        });

        // REDO
        redoBtn.addActionListener(e -> {
            if (!redo.isEmpty()) {
                undo.push(area.getText());
                area.setText(redo.pop());
            } else {
                area.setText("Nothing to Redo");
            }
        });

        f.setVisible(true);
    }
}