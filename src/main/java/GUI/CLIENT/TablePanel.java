package GUI.CLIENT;

import FUNCTION.ActionClick;
import Hibernate.Bill;
import Hibernate.Staff;
import Hibernate.Tables;
import LIB.WrapLayout;
import FUNCTION.ShowItemControl;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class TablePanel extends JPanel {
    JLabel lbTitle;
    JPanel panelTables = new JPanel();

    ActionClick actionClick;
    Tables tablesNow;
    Bill billNow;
    Staff staff;

    public TablePanel(ActionClick actionClick, Staff staff) {
        this.actionClick = actionClick;
        this.staff = staff;
        setLayout(new BorderLayout(5, 5));

        lbTitle = new JLabel("Chọn bàn", SwingConstants.CENTER);
        lbTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
        lbTitle.setPreferredSize(new Dimension(0, 50));
        lbTitle.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        panelTables.setLayout(new WrapLayout(FlowLayout.LEFT, 5, 5));

        showTable();

        add(lbTitle, BorderLayout.NORTH);
        add(panelTables, BorderLayout.CENTER);
    }

    public void showTable() {
        panelTables.removeAll();

        List<Tables> tablesList = ShowItemControl.getAllTable();

        for (Tables table : tablesList) {
            JLabel lbTable = new JLabel("Bàn " + table.getId_table(), SwingConstants.CENTER);
            lbTable.setPreferredSize(new Dimension(120, 120));
            lbTable.setMaximumSize(new Dimension(120, 120));
            lbTable.setAlignmentX(Component.CENTER_ALIGNMENT);
            lbTable.setOpaque(true);

            if (table.getStatus() == 0) {
                lbTable.setBackground(new Color(0, 175, 0));
            } else if (table.getStatus() == 1) {
                lbTable.setBackground(new Color(208, 0, 0));
            } else if (table.getStatus() == 2) {
                lbTable.setBackground(new Color(168, 168, 168));
                lbTable.setEnabled(false);
            }

            lbTable.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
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
                                tablesNow = table;
                                lbTable.setBackground(new Color(208, 0, 0));
                                actionClick.setTableNowToBillDetails(table, billNow);
                            } else {
                                JOptionPane.showMessageDialog(null, "Vui lòng nhập số điện thoại.");
                            }
                        }
                    } else if (table.getStatus() == 1) {
                        billNow = ShowItemControl.getBillByTable(table);
                        tablesNow = table;
                        actionClick.setTableNowToBillDetails(table, billNow);
                    }
                }
            });

            panelTables.add(lbTable);
        }

        repaint();
        revalidate();
    }
}
