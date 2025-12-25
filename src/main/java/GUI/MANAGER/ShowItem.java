package GUI.MANAGER;

import FUNCTION.ActionClick;
import FUNCTION.DetailRightControl;
import FUNCTION.ShowItemControl;
import Hibernate.Bill;
import Hibernate.Item;
import Hibernate.Staff;
import Hibernate.Tables;
import LIB.WrapLayout;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;


public class ShowItem extends JPanel {
    JPanel panelItem;
    JScrollPane scrollPaneItem;
    JPanel panelTable;
    JScrollPane scrollPaneTable;
    JButton btnAddItem;
    JButton btnAddTable;
    JLabel lbTableName;

    ActionClick actionClick;

    List<Item> itemsLists;
    List<Tables> tablesLists;
    Bill billNow;
    Tables tableNow = null;

    private String curType;
    private Staff staff;

    public String getCurType() {
        return curType;
    }

    public void setCurType(String curType) {
        this.curType = curType;

        this.remove(lbTableName);
        this.remove(btnAddItem);
        if (curType.equals("order")) {
            add(lbTableName, BorderLayout.NORTH);
            panelTable.remove(btnAddTable);
        } else if (curType.equals("manager")) {
            add(btnAddItem, BorderLayout.NORTH);
            showTable();
        }
        showItem("all");
        repaint();
        revalidate();
    }

    public ShowItem(JFrame frame, ActionClick actionClick, Staff staff) {
        this.actionClick = actionClick;
        this.staff = staff;
        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        lbTableName = new JLabel("Vui lòng chọn bàn");

        btnAddItem = new JButton("Thêm món");
        btnAddItem.setPreferredSize(new Dimension(300, 30));

        panelItem = new JPanel();
        panelItem.setLayout(new WrapLayout(FlowLayout.LEFT, 10, 10));
        scrollPaneItem = new JScrollPane(panelItem);

        panelTable = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        scrollPaneTable = new JScrollPane(panelTable);
        btnAddTable = new JButton("+");
        btnAddTable.setPreferredSize(new Dimension(50, 50));
        btnAddTable.setFont(new Font("Tahoma", Font.BOLD, 20));

        btnAddTable.addActionListener(e -> {
            ShowItemControl.createNewTable();
            showTable();
        });

        setCurType("order");
        showItem("all");
        showTable();

        add(scrollPaneItem, BorderLayout.CENTER);
        add(scrollPaneTable, BorderLayout.SOUTH);
    }

    public void showItem(String type) {
        panelItem.removeAll();
        itemsLists = ShowItemControl.getItem(type);

        for (Item item : itemsLists) {
            JPanel panelItems = new JPanel(new BorderLayout());
            panelItems.setPreferredSize(new Dimension(200, 240));
            panelItems.setMaximumSize(new Dimension(200, 240));
            panelItems.setBorder(BorderFactory.createLineBorder(Color.GRAY));

            JPanel panelText = new JPanel(new BorderLayout());
            JLabel lblAnh = new JLabel("ẢNH", SwingConstants.CENTER); // Vị trí chèn ảnh
            lblAnh.setPreferredSize(new Dimension(200, 200));
            lblAnh.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            panelItems.add(lblAnh, BorderLayout.CENTER);

            if (item.getImage() != null) {
                Image imgItem = new ImageIcon(item.getImage()).getImage()
                        .getScaledInstance(180, 180, Image.SCALE_SMOOTH);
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
                    if (curType.equals("manager")) {
                        actionClick.getItemClick(item);
                    } else if (curType.equals("order")) {
                        if (tableNow != null) {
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

                                if (item.getQuantity() > quantityInsert) {
                                    if (quantityInsert > 0) {
                                        ShowItemControl.insertToDetail(billNow, item, quantityInsert, note);
                                        ShowItemControl.reduceQuantity(item, quantityInsert);
                                        actionClick.insert(tableNow, billNow);
                                    }
                                } else {
                                    JOptionPane.showMessageDialog(null, "Số lượng không đủ");
                                }
                            }
                        } else JOptionPane.showMessageDialog(null, "Vui lòng chọn bàn");
                    }
                }
            });

            panelItem.add(panelItems);
        }

        panelItem.revalidate();
        panelItem.repaint();
    }

    public void showTable() {
        panelTable.removeAll();
        if (curType.equals("manager")) {
            panelTable.add(btnAddTable);
        }

        tablesLists = new ArrayList<>();

        tablesLists = ShowItemControl.getAllTable();

        for (Tables table : tablesLists) {
            JButton btnTable = new JButton("Bàn" + table.getId_table());
            btnTable.setPreferredSize(new Dimension(80, 50));
            if (table.getStatus() == 0) {
                btnTable.setBackground(new Color(0, 175, 0));
            } else {
                btnTable.setBackground(new Color(208, 0, 0));
            }

            panelTable.add(btnTable);

            btnTable.addActionListener(e -> {
                if (curType.equals("order")) {
                    if (table.getStatus() == 0) {
                        JPanel panel = new JPanel(new BorderLayout(5, 5));
                        JLabel label = new JLabel("Nhập số điện thoại khách:");
                        JTextField tfPhone = new JTextField();

                        panel.add(label, BorderLayout.NORTH);
                        panel.add(tfPhone, BorderLayout.CENTER);

                        int result = JOptionPane.showConfirmDialog(
                                null,
                                panel,
                                "Tạo hoá đơn mới",
                                JOptionPane.OK_CANCEL_OPTION,
                                JOptionPane.PLAIN_MESSAGE
                        );

                        if (result == JOptionPane.OK_OPTION) {
                            String phone = tfPhone.getText().trim();
                            if (!(phone.length() < 10)) {
                                if (!ShowItemControl.checkHaveCus(phone)) {
                                    System.out.println(phone);
                                    JOptionPane.showMessageDialog(null, "Chưa có khách hàng, tạo mới");
                                    ShowItemControl.createnewCus(phone);
                                }
                                ShowItemControl.createNewBill(table, staff.getId_staff(), phone);
                                ShowItemControl.changeStatusTable(table, 1);
                                billNow = ShowItemControl.getBillByTable(table);
                                tableNow = table;
                                btnTable.setBackground(new Color(208, 0, 0));
                                lbTableName.setText("Bàn " + table.getId_table());
                                actionClick.setTableNowToBillDetails(table, billNow);
                            } else {
                                JOptionPane.showMessageDialog(null, "Vui lòng nhập số điện thoại.");
                            }
                        }
                    } else {
                        billNow = ShowItemControl.getBillByTable(table);
                        tableNow = table;
                        lbTableName.setText("Bàn " + table.getId_table());
                        actionClick.setTableNowToBillDetails(table, billNow);
                    }
                } else if (curType.equals("manager")) {
                    int confirm = JOptionPane.showConfirmDialog(
                            null,
                            "Bạn có chắc chắn muốn xoá bàn \"" + table + "\" không?",
                            "Xác nhận xoá bàn",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.WARNING_MESSAGE
                    );

                    if (confirm == JOptionPane.YES_OPTION) {
                        ShowItemControl.deleteTable(table);
                        showTable();
                    }
                }
            });

        }
        repaint();
        revalidate();
    }

    public void showItemFind(String name) {
        panelItem.removeAll();
        itemsLists = ShowItemControl.getItemFind(name);

        for (Item item : itemsLists) {
            JPanel panelItems = new JPanel(new BorderLayout());
            panelItems.setPreferredSize(new Dimension(200, 240));
            panelItems.setMaximumSize(new Dimension(200, 240));
            panelItems.setBorder(BorderFactory.createLineBorder(Color.GRAY));

            JPanel panelText = new JPanel(new BorderLayout());
            JLabel lblAnh = new JLabel("ẢNH", SwingConstants.CENTER); // Vị trí chèn ảnh
            lblAnh.setPreferredSize(new Dimension(200, 200));
            lblAnh.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            panelItems.add(lblAnh, BorderLayout.CENTER);

            if (item.getImage() != null) {
                Image imgItem = new ImageIcon(item.getImage()).getImage()
                        .getScaledInstance(180, 180, Image.SCALE_SMOOTH);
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
                    if (curType.equals("manager")) {
                        actionClick.getItemClick(item);
                    } else if (curType.equals("order")) {
                        if (tableNow != null) {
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

                                if (item.getQuantity() > quantityInsert) {
                                    if (quantityInsert > 0) {
                                        ShowItemControl.insertToDetail(billNow, item, quantityInsert, note);
                                        ShowItemControl.reduceQuantity(item, quantityInsert);
                                        actionClick.insert(tableNow, billNow);
                                    }
                                } else {
                                    JOptionPane.showMessageDialog(null, "Số lượng không đủ");
                                }
                            }
                        } else JOptionPane.showMessageDialog(null, "Vui lòng chọn bàn");
                    }
                }
            });

            panelItem.add(panelItems);
        }

        panelItem.revalidate();
        panelItem.repaint();
    }
}
