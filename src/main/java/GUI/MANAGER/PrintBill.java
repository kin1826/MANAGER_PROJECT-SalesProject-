package GUI.MANAGER;

import Hibernate.Detail;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class PrintBill extends JDialog {

    public PrintBill(List<Detail> detailList) {
        setTitle("Provisional Invoice");
        setLayout(new BorderLayout(5, 5));

        JPanel panelText = new JPanel();
        panelText.setPreferredSize(new Dimension(300, 130));
        panelText.setMinimumSize(new Dimension(300, 130));
        panelText.setLayout(new BoxLayout(panelText, BoxLayout.Y_AXIS));

        JLabel lbRes = new JLabel("Ken Beer");
        lbRes.setFont(new Font("Tahoma", Font.BOLD, 30));
        lbRes.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lbType = new JLabel("Phiếu tạm tính");
        lbType.setFont(new Font("Tahoma", Font.BOLD, 24));
        lbType.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lbCode = new JLabel("Mã hóa đơn: ");
        lbCode.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbCode.setFont(new Font("Tahoma", Font.BOLD, 12));
        lbCode.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        JLabel lbDate = new JLabel(LocalDateTime.now().toString());
        lbDate.setFont(new Font("Tahoma", Font.BOLD, 12));
        lbDate.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelText.add(lbRes);
        panelText.add(lbType);
        panelText.add(lbCode);
        panelText.add(lbDate);

        JPanel panelTable = new JPanel();
        panelTable.setLayout(new BoxLayout(panelTable, BoxLayout.Y_AXIS));
        panelTable.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        for (Detail details : detailList) {
            lbCode.setText(lbCode.getText() + details.getIdBill().getId_bill());

            JPanel row = new JPanel(new BorderLayout(10, 0));
            row.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

            JLabel lbItemName = new JLabel(details.getIdItem().getName());
            lbItemName.setFont(new Font("Tahoma", Font.PLAIN, 14));

            JLabel lbQuantity = new JLabel("x" + details.getQuantity());
            lbQuantity.setFont(new Font("Tahoma", Font.BOLD, 14));
            lbQuantity.setHorizontalAlignment(SwingConstants.RIGHT);

            row.add(lbItemName, BorderLayout.WEST);
            row.add(lbQuantity, BorderLayout.EAST);

            panelTable.add(row);
        }

        JLabel lbThanks = new JLabel("Xin cảm ơn", SwingConstants.CENTER);
        lbThanks.setFont(new Font("Tahoma", Font.BOLD, 16));
        lbThanks.setBorder(BorderFactory.createEmptyBorder(10, 10, 30, 10));

        add(panelText, BorderLayout.NORTH);
        add(panelTable, BorderLayout.CENTER);
        add(lbThanks, BorderLayout.SOUTH);

        setResizable(false);
        setLocationRelativeTo(null);
        setModal(true);
        pack();
    }

    public PrintBill(List<Detail> detailList, int sumBill) {
        setTitle("Provisional Invoice");
        setLayout(new BorderLayout(5, 5));

        JPanel panelText = new JPanel();
        panelText.setPreferredSize(new Dimension(300, 130));
        panelText.setMinimumSize(new Dimension(300, 130));
        panelText.setLayout(new BoxLayout(panelText, BoxLayout.Y_AXIS));

        JLabel lbRes = new JLabel("Ken Beer", SwingConstants.CENTER);
        lbRes.setFont(new Font("Tahoma", Font.BOLD, 30));
        lbRes.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lbType = new JLabel("Phiếu tạm tính");
        lbType.setFont(new Font("Tahoma", Font.BOLD, 24));
        lbType.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lbCode = new JLabel("Mã hóa đơn: ");
        lbCode.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbCode.setFont(new Font("Tahoma", Font.BOLD, 12));
        lbCode.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        JLabel lbDate = new JLabel(LocalDateTime.now().toString());
        lbDate.setFont(new Font("Tahoma", Font.BOLD, 12));
        lbDate.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelText.add(lbRes);
        panelText.add(lbType);
        panelText.add(lbCode);
        panelText.add(lbDate);

        JPanel panelTable = new JPanel();
        panelTable.setLayout(new BoxLayout(panelTable, BoxLayout.Y_AXIS));
        panelTable.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        for (Detail details : detailList) {
            lbCode.setText(lbCode.getText() + details.getIdBill().getId_bill());

            JPanel row = new JPanel(new BorderLayout(10, 0));
            row.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

            JLabel lbItemName = new JLabel(details.getIdItem().getName());
            lbItemName.setFont(new Font("Tahoma", Font.PLAIN, 14));

            JLabel lbQuantity = new JLabel("x" + details.getQuantity());
            lbQuantity.setFont(new Font("Tahoma", Font.BOLD, 12));
            lbQuantity.setHorizontalAlignment(SwingConstants.RIGHT);

            row.add(lbItemName, BorderLayout.WEST);
            row.add(lbQuantity, BorderLayout.EAST);

            panelTable.add(row);
        }

        JPanel panelSum = new JPanel(new BorderLayout(10, 0));
        panelSum.setBorder(BorderFactory.createMatteBorder(1, 0, 1, 0, Color.BLACK));
        JLabel lbSum = new JLabel("Tổng: ");
        lbSum.setFont(new Font("Tahoma", Font.BOLD, 14));

        JLabel lbSumNum = new JLabel(String.format("%,d", sumBill) + "đ");
        lbSumNum.setFont(new Font("Tahoma", Font.BOLD, 14));
        lbSumNum.setHorizontalAlignment(SwingConstants.RIGHT);

        panelSum.add(lbSum, BorderLayout.WEST);
        panelSum.add(lbSumNum, BorderLayout.EAST);

        panelTable.add(panelSum);

        JPanel panelThanks = new JPanel(new BorderLayout(5, 5));
        Image icon = new ImageIcon(Objects.requireNonNull(getClass().getResource("/IMG/qr.jpg"))).getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);

        JPanel imagePanel = new JPanel();
        imagePanel.setPreferredSize(new Dimension(200, 200));
        imagePanel.setMaximumSize(new Dimension(200, 200));
        imagePanel.setLayout(new BorderLayout());

        JLabel lbQR = new JLabel(new ImageIcon(icon), SwingConstants.CENTER);
        lbQR.setHorizontalAlignment(SwingConstants.CENTER);
        lbQR.setBackground(Color.GRAY);
        imagePanel.add(lbQR, BorderLayout.CENTER);

        JPanel panelTextBottom = new JPanel(new BorderLayout(5, 5));

        panelTextBottom.add(new JLabel("MB BANK - 0000000000000", SwingConstants.CENTER), BorderLayout.NORTH);

        JLabel lbThanks = new JLabel("Xin cảm ơn", SwingConstants.CENTER);
        lbThanks.setFont(new Font("Tahoma", Font.BOLD, 16));
        lbThanks.setBorder(BorderFactory.createEmptyBorder(0, 10, 30, 10));
        panelTextBottom.add(lbThanks, BorderLayout.CENTER);

        panelThanks.add(imagePanel, BorderLayout.CENTER);
        panelThanks.add(panelTextBottom, BorderLayout.SOUTH);

        add(panelText, BorderLayout.NORTH);
        add(panelTable, BorderLayout.CENTER);
        add(panelThanks, BorderLayout.SOUTH);

        setResizable(false);
        setLocationRelativeTo(null);
        setModal(true);
        pack();
    }
}
