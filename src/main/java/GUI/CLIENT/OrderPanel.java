package GUI.CLIENT;

import FUNCTION.ActionClick;
import FUNCTION.ShowItemControl;
import Hibernate.Bill;
import Hibernate.Item;
import Hibernate.Tables;
import LIB.WrapLayout;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class OrderPanel extends JPanel {
    JPanel topPanel = new JPanel();
    JButton btnBack = new JButton("<- Trở về chi tiết");
    JLabel lbTable = new JLabel();

    JPanel panelCenter = new JPanel();
    JPanel panelTopCenter = new JPanel();
    JPanel panelButtons = new JPanel();
    JButton btnFood = new JButton("Đồ ăn");
    JButton btnDrink = new JButton("Thức uống");
    JButton btnOther = new JButton("Khác");
    JButton btnAll = new JButton("Tất cả");
    JPanel panelFind = new JPanel();
    JTextField tfFind = new JTextField();
    JButton btnFind = new JButton("🔍");
    JPanel panelItem = new JPanel();

    ActionClick actionClick;
    private Tables tables;
    private Bill bill;

    public Tables getTables() {
        return tables;
    }

    public void setTables(Tables tables) {
        this.tables = tables;
    }

    public Bill getBill() {
        return bill;
    }

    public void setBill(Bill bill) {
        this.bill = bill;
    }

    public OrderPanel(ActionClick actionClick) {
        this.actionClick = actionClick;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        topPanel.setLayout(new GridLayout(1, 3, 5, 5));
        topPanel.add(btnBack);
        topPanel.add(lbTable);

        panelCenter.setLayout(new BorderLayout(5, 5));

        panelTopCenter.setLayout(new BorderLayout(5, 5));
        panelButtons.setLayout(new GridLayout(1, 4, 5, 5));
        panelButtons.add(btnFood);
        panelButtons.add(btnDrink);
        panelButtons.add(btnOther);
        panelButtons.add(btnAll);

        panelFind.setLayout(new BorderLayout(5, 5));
        panelFind.add(tfFind, BorderLayout.CENTER);
        panelFind.add(btnFind, BorderLayout.EAST);

        panelTopCenter.add(panelButtons, BorderLayout.NORTH);
        panelTopCenter.add(panelFind, BorderLayout.SOUTH);

        panelItem.setLayout(new WrapLayout(FlowLayout.LEFT, 5, 5));
        JScrollPane scrollPane = new JScrollPane(panelItem);

        panelCenter.add(panelTopCenter, BorderLayout.NORTH);
        panelCenter.add(scrollPane, BorderLayout.CENTER);

        btnFood.addActionListener(e -> {
            showItem("food");
        });
        btnDrink.addActionListener(e -> {
            showItem("drink");
        });
        btnOther.addActionListener(e -> {
            showItem("other");
        });
        btnAll.addActionListener(e -> {
            showItem("all");
        });
        btnFind.addActionListener(e -> {
            showItemFind(tfFind.getText());
        });

        add(topPanel, BorderLayout.NORTH);
        add(panelCenter, BorderLayout.CENTER);
    }

    public void showItem(String type) {
        panelItem.removeAll();
        List<Item> itemsLists = ShowItemControl.getItem(type);

        for (Item item : itemsLists) {
            JPanel panelItems = new JPanel(new BorderLayout());
            panelItems.setPreferredSize(new Dimension(180, 220));
            panelItems.setMaximumSize(new Dimension(180, 220));
            panelItems.setBorder(BorderFactory.createLineBorder(Color.GRAY));

            JPanel panelText = new JPanel(new BorderLayout());
            JLabel lblAnh = new JLabel("ẢNH", SwingConstants.CENTER);
            lblAnh.setPreferredSize(new Dimension(180, 180));
            lblAnh.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            panelItems.add(lblAnh, BorderLayout.CENTER);

            if (item.getImage() != null) {
                Image imgItem = new ImageIcon(item.getImage()).getImage()
                        .getScaledInstance(170, 170, Image.SCALE_SMOOTH);
                lblAnh.setIcon(new ImageIcon(imgItem));

                lblAnh.setAlignmentX(Component.CENTER_ALIGNMENT);
            }

            JLabel lblTen = new JLabel(item.getName(), SwingConstants.LEFT);
            panelText.add(lblTen, BorderLayout.NORTH);
            JLabel lbPrice = new JLabel(item.getPrice() + "", SwingConstants.LEFT);
            lbPrice.setForeground(Color.BLUE);
            panelText.add(lbPrice, BorderLayout.SOUTH);

            panelItems.add(panelText, BorderLayout.SOUTH);

            panelItems.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (tables != null) {
                        SpinnerNumberModel model = new SpinnerNumberModel(0, 0, 100, 1);
                        JSpinner spinner = new JSpinner(model);
                        JTextField tfNote = new JTextField();

                        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));
                        panel.add(new JLabel("Số lượng:"));
                        panel.add(spinner);
                        panel.add(new JLabel("Ghi chú:"));
                        panel.add(tfNote);

                        int option = JOptionPane.showConfirmDialog(
                                null,
                                panel,
                                "Thêm món ăn",
                                JOptionPane.OK_CANCEL_OPTION
                        );

                        if (option == JOptionPane.OK_OPTION) {
                            int quantityInsert = (Integer) spinner.getValue();
                            String note = "";
                            note = tfNote.getText();

                            if (item.getType().equals("drink")) {
                                if (item.getQuantity() > quantityInsert) {
                                    if (quantityInsert > 0) {
                                        ShowItemControl.insertToDetail(bill, item, quantityInsert, note);
                                        ShowItemControl.reduceQuantity(item, quantityInsert);
                                        actionClick.insert(tables, bill);
                                    }
                                } else {
                                    JOptionPane.showMessageDialog(null, "Số lượng không đủ");
                                }
                            } else {
                                if (quantityInsert > 0) {
                                    ShowItemControl.insertToDetail(bill, item, quantityInsert, note);
                                    actionClick.insert(tables, bill);
                                }

                            }

                        }
                    } else JOptionPane.showMessageDialog(null, "Vui lòng chọn bàn");
                }
            });

            panelItem.add(panelItems);
        }

        panelItem.revalidate();
        panelItem.repaint();
    }

    public void showItemFind(String name) {
        panelItem.removeAll();
        List<Item> itemsLists = ShowItemControl.getItemFind(name);

        for (Item item : itemsLists) {
            JPanel panelItems = new JPanel(new BorderLayout());
            panelItems.setPreferredSize(new Dimension(180, 220));
            panelItems.setMaximumSize(new Dimension(180, 220));
            panelItems.setBorder(BorderFactory.createLineBorder(Color.GRAY));

            JPanel panelText = new JPanel(new BorderLayout());
            JLabel lblAnh = new JLabel("ẢNH", SwingConstants.CENTER);
            lblAnh.setPreferredSize(new Dimension(180, 180));
            lblAnh.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            panelItems.add(lblAnh, BorderLayout.CENTER);

            if (item.getImage() != null) {
                Image imgItem = new ImageIcon(item.getImage()).getImage()
                        .getScaledInstance(170, 170, Image.SCALE_SMOOTH);
                lblAnh.setIcon(new ImageIcon(imgItem));

                lblAnh.setAlignmentX(Component.CENTER_ALIGNMENT);
            }

            JLabel lblTen = new JLabel(item.getName(), SwingConstants.LEFT);
            panelText.add(lblTen, BorderLayout.NORTH);
            JLabel lbPrice = new JLabel(item.getPrice() + "", SwingConstants.LEFT);
            lbPrice.setForeground(Color.BLUE);
            panelText.add(lbPrice, BorderLayout.SOUTH);

            panelItems.add(panelText, BorderLayout.SOUTH);

            panelItems.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (tables != null) {
                        SpinnerNumberModel model = new SpinnerNumberModel(0, 0, 100, 1);
                        JSpinner spinner = new JSpinner(model);
                        JTextField tfNote = new JTextField();

                        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));
                        panel.add(new JLabel("Số lượng:"));
                        panel.add(spinner);
                        panel.add(new JLabel("Ghi chú:"));
                        panel.add(tfNote);

                        int option = JOptionPane.showConfirmDialog(
                                null,
                                panel,
                                "Thêm món ăn",
                                JOptionPane.OK_CANCEL_OPTION
                        );

                        if (option == JOptionPane.OK_OPTION) {
                            int quantityInsert = (Integer) spinner.getValue();
                            String note = "";
                            note = tfNote.getText();

                            if (item.getType().equals("drink")) {
                                if (item.getQuantity() > quantityInsert) {
                                    if (quantityInsert > 0) {
                                        ShowItemControl.insertToDetail(bill, item, quantityInsert, note);
                                        ShowItemControl.reduceQuantity(item, quantityInsert);
                                        actionClick.insert(tables, bill);
                                    }
                                } else {
                                    JOptionPane.showMessageDialog(null, "Số lượng không đủ");
                                }
                            } else {
                                if (quantityInsert > 0) {
                                    ShowItemControl.insertToDetail(bill, item, quantityInsert, note);
                                    actionClick.insert(tables, bill);
                                }

                            }

                        }
                    } else JOptionPane.showMessageDialog(null, "Vui lòng chọn bàn");
                }
            });

            panelItem.add(panelItems);
        }

        panelItem.revalidate();
        panelItem.repaint();
    }
}
