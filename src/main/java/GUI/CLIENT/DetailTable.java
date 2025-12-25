package GUI.CLIENT;

import FUNCTION.ActionClick;
import FUNCTION.DetailRightControl;
import FUNCTION.ShowItemControl;
import Hibernate.Bill;
import Hibernate.Detail;
import Hibernate.Tables;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class DetailTable extends JPanel {
    JPanel topPanel = new JPanel();
    JButton btnBack = new JButton("<- Trở về");
    JLabel lbTable = new JLabel();

    JPanel panelCenter = new JPanel();
    JLabel lbTitle = new JLabel("", SwingConstants.CENTER);
    JPanel panelList = new JPanel();
    JScrollPane scrPanelList;
    JLabel lbSum = new JLabel();

    JButton btnOrder = new JButton("Thêm món");

    ActionClick actionClick;
    Tables tableNow;
    Bill billNow;

    private int sumBill;

    public DetailTable(ActionClick actionClick) {
        this.actionClick = actionClick;

        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        topPanel.setLayout(new GridLayout(1, 3, 5, 5));
        topPanel.add(btnBack);
        topPanel.add(lbTable);

        panelCenter.setLayout(new BorderLayout(5, 5));
        scrPanelList = new JScrollPane(panelList);
        panelList.setLayout(new BoxLayout(panelList, BoxLayout.Y_AXIS));
        panelCenter.add(lbTitle, BorderLayout.NORTH);
        panelCenter.add(scrPanelList, BorderLayout.CENTER);
        panelCenter.add(lbSum, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(panelCenter, BorderLayout.CENTER);
        add(btnOrder, BorderLayout.SOUTH);
    }

    public void billDetail(Tables tables, Bill bill) {
        this.tableNow = tables;
        this.billNow = bill;
        lbTable.setText("Bàn " + tables.getId_table());
        lbTitle.setText("Chi tiết bàn " + tables.getId_table());
        lbTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        sumBill = 0;
        lbSum.setText("");
        panelList.removeAll();

        List<Detail> detailList = DetailRightControl.getDetailOfBill(bill);

        for (Detail detail : detailList) {
            JPanel panelDetail = new JPanel(new BorderLayout(10, 10));
            panelDetail.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            panelDetail.setBackground(Color.WHITE);
            panelDetail.setPreferredSize(new Dimension(0, 70));
            panelDetail.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));

            JLabel lbImage = new JLabel("ẢNH", SwingConstants.CENTER);
            lbImage.setPreferredSize(new Dimension(60, 60));

            if (detail.getIdItem().getImage() != null) {
                Image img = new ImageIcon(detail.getIdItem().getImage()).getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                lbImage.setIcon(new ImageIcon(img));
            }

            JPanel panelInfo = new JPanel(new GridLayout(2, 1));
            JLabel lbName = new JLabel(detail.getIdItem().getName());
            lbName.setFont(new Font("Arial", Font.BOLD, 14));

            int price = detail.getIdItem().getPrice();
            int quantity = detail.getQuantity();
            int totalPrice = price * quantity;
            this.sumBill += totalPrice;
            lbSum.setText("Tổng tiền: " + String.format("%,d", this.sumBill) + "đ");

            JLabel lbPriceQty = new JLabel(
                    String.format("%,d x %d", price, quantity)
            );
            panelInfo.add(lbName);
            panelInfo.add(lbPriceQty);

            panelDetail.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    SpinnerNumberModel model = new SpinnerNumberModel(detail.getQuantity(), 0, 100, 1);
                    JSpinner spinner = new JSpinner(model);

                    int option = JOptionPane.showConfirmDialog(
                            null,
                            spinner,
                            "Sửa số lượng món",
                            JOptionPane.OK_CANCEL_OPTION
                    );

                    if (option == JOptionPane.OK_OPTION) {
                        int newQty = (Integer) spinner.getValue();
                        int currentQty = detail.getQuantity();
                        int stockAvailable = detail.getIdItem().getQuantity();

                        int diff = newQty - currentQty;

                        if (diff != 0) {
                            if (diff > 0) {
                                if (diff <= stockAvailable) {
                                    DetailRightControl.updateQuantityDetail(detail, newQty);
                                    ShowItemControl.reduceQuantity(detail.getIdItem(), diff);
                                    billDetail(tables, bill);
                                } else {
                                    JOptionPane.showMessageDialog(null, "Số lượng không đủ");
                                }
                            } else {
                                DetailRightControl.updateQuantityDetail(detail, newQty);
                                ShowItemControl.reduceQuantity(detail.getIdItem(), diff); // diff âm → sẽ cộng vào kho
                                billDetail(tables, bill);
                            }
                        }
                    }
                }
            });

            panelDetail.add(lbImage, BorderLayout.WEST);
            panelDetail.add(panelInfo, BorderLayout.CENTER);

            panelList.add(panelDetail);
            panelList.add(Box.createVerticalStrut(5));
        }

        repaint();
        revalidate();
    }

    public void setup() {

    }
}
