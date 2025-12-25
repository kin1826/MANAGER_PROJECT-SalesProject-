package GUI.MANAGER;

import javax.swing.*;
import java.awt.*;

public class InternalChat extends JPanel {
    JLabel lbTitle = new JLabel("Tin nhắn nội bộ");
    JTextArea taText = new JTextArea();
    JTextField tfChat = new JTextField();
    JButton btnSend = new JButton("Gửi");

    public InternalChat() {
        setPreferredSize(new Dimension(250, 0));
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 10));

        add(lbTitle, BorderLayout.NORTH);
        add(taText, BorderLayout.CENTER);

        taText.setEditable(false);

        JPanel panelBottom = new JPanel(new BorderLayout(5, 5));
        panelBottom.add(tfChat, BorderLayout.CENTER);
        panelBottom.add(btnSend, BorderLayout.EAST);
        add(panelBottom, BorderLayout.SOUTH);
    }
}
