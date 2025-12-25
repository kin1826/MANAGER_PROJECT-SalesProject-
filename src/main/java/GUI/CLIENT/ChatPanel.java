package GUI.CLIENT;

import LIB.WrapLayout;

import javax.swing.*;
import java.awt.*;

public class ChatPanel extends JPanel {
    JLabel lbTitle;
    JTextArea taText = new JTextArea();
    JTextField tfChat = new JTextField();
    JButton btnSend = new JButton("Gửi");

    public ChatPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        lbTitle = new JLabel("Tin nhắn nội bộ", SwingConstants.CENTER);
        lbTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
        lbTitle.setPreferredSize(new Dimension(0, 50));
        lbTitle.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        add(lbTitle, BorderLayout.NORTH);
        add(taText, BorderLayout.CENTER);

        taText.setEditable(false);

        JPanel panelBottom = new JPanel(new BorderLayout(5, 5));
        panelBottom.add(tfChat, BorderLayout.CENTER);
        panelBottom.add(btnSend, BorderLayout.EAST);
        add(panelBottom, BorderLayout.SOUTH);
    }
}
