package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class GeckoFrame extends JFrame implements ActionListener {
    private JTextArea displayArea;
    private JButton showGeckosButton;

    private ArrayList<Gecko> geckos;

    public GeckoFrame() {
        geckos = new ArrayList<>();
        geckos.add(new Harlequin("Crested Gecko", "Laranja", "Fêmea", 2020, 150.00, true, "Laranja", 7));
        geckos.add(new Tiger("Leopard Gecko", "Amarelo", "Macho", 2019, 200.00, true, "Preto", true));
        geckos.add(new Pinstripe("Crested Gecko", "Laranja", "Fêmea", 2020, 180.00, true, "Laranja", 8, true, "Cauda"));

        setTitle("Gecko Inventory");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        add(scrollPane, BorderLayout.CENTER);

        showGeckosButton = new JButton("Show Geckos");
        showGeckosButton.addActionListener(this);
        add(showGeckosButton, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == showGeckosButton) {
            displayArea.setText("");
            for (Gecko gecko : geckos) {
                displayArea.append(gecko.toString() + "\n");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GeckoFrame frame = new GeckoFrame();
            frame.setVisible(true);
        });
    }
}
