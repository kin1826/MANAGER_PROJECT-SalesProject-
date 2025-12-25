package GUI.MANAGER;

import FUNCTION.ActionClick;
import FUNCTION.LoginControl;
import Hibernate.Bill;
import Hibernate.Item;
import Hibernate.Staff;
import Hibernate.Tables;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

public class ServerInterface extends JFrame implements ActionClick {
    JPanel topPanel;
    AsidePanel asidePanel;
    ShowItem showItem;
    DetailRight detailRight;
    InternalChat internalChat;
    ShowStaff showStaff;

    JPanel panelEast;

    JTextField tfFind;
    JLabel lbCurType;
    JButton btnManager;
    JButton btnOrder;
    JButton btnLogout;

    Socket socket;
    DataOutputStream out;
    DataInputStream in;

    public ServerInterface(Staff staff) throws IOException {
        setTitle("Quản Lý Quán Nhậu");
        setSize(1330, 750);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        try {
            socket = new Socket("localhost", 8888);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        out = new DataOutputStream(socket.getOutputStream());
        in = new DataInputStream(socket.getInputStream());

        out.writeUTF(staff.getName());

        new Thread(() -> {
            try {
                while (true) {
                    String mes = in.readUTF();
                    if (!(mes.equals("11*table*join*12") || mes.equals("11*table*leave*12") || mes.equals("22*change*status*bill*23"))) {
                        SwingUtilities.invokeLater(() -> {
                            internalChat.taText.append("\n" + mes);
                            internalChat.repaint();
                            internalChat.revalidate();
                        });
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();

        topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tfFind = new JTextField(30);
        JButton btnTim = new JButton("Tìm món");
        btnManager = new JButton("Quản lý");
        btnOrder = new JButton("Order");
        topPanel.add(new JLabel("Tìm món:"));
        lbCurType = new JLabel("Order");
        btnLogout = new JButton("Đăng xuất");
        btnLogout.setForeground(Color.RED);
        btnOrder.setBackground(new Color(0, 175, 0));
        btnManager.setBackground(new Color(168, 168, 168));
        topPanel.add(tfFind);
        topPanel.add(btnTim);
        topPanel.add(btnManager);
        topPanel.add(btnOrder);
        topPanel.add(btnLogout);

        asidePanel = new AsidePanel(this);
        showItem = new ShowItem(this, this, staff);
        detailRight = new DetailRight(this, this);
        internalChat = new InternalChat();
        panelEast = new JPanel(new BorderLayout());
        panelEast.add(detailRight, BorderLayout.WEST);
        panelEast.add(internalChat, BorderLayout.EAST);
        showStaff = new ShowStaff(this, this);

        btnOrder.addActionListener(e -> {
            remove(showStaff);
            add(showItem, BorderLayout.CENTER);
            asidePanel.changeType("order");
            showItem.setCurType("order");
            detailRight.defaultDisplay();
            btnOrder.setBackground(new Color(0, 175, 0));
            btnManager.setBackground(new Color(168, 168, 168));
        });
        btnManager.addActionListener(e -> {
            asidePanel.changeType("manager");
            showItem.setCurType("manager");
            detailRight.loadDetailRight("addItem");
            btnManager.setBackground(new Color(0, 175, 0));
            btnOrder.setBackground(new Color(168, 168, 168));
        });
        btnTim.addActionListener(e -> {
            showItem.showItemFind(tfFind.getText());
        });
        btnLogout.addActionListener(e -> {
            dispose();

            LoginControl.changeStatusStaff(staff, 0);
            SwingUtilities.invokeLater(() -> new Login().setVisible(true));
        });

        showItem.btnAddItem.addActionListener(e -> {
            detailRight.loadDetailRight("addItem");
            detailRight.setVisible(true);
            panelEast.revalidate();
            panelEast.repaint();
        });
        showStaff.btnAddStaff.addActionListener(e -> {
            detailRight.addStaff();
            repaint();
            revalidate();
        });

        asidePanel.btnStaff.addActionListener(e -> {
            remove(showItem);
            add(showStaff, BorderLayout.CENTER);
            showStaff.loadStaff();
            detailRight.addStaff();
            repaint();
            revalidate();
        });
        asidePanel.btnFinance.addActionListener(e -> {
            remove(showItem);
            add(showStaff, BorderLayout.CENTER);
            showStaff.loadIncome();
            detailRight.defaultDisplay();
            repaint();
            revalidate();
        });

        //sendMes
        internalChat.btnSend.addActionListener(e -> {
            if (!internalChat.tfChat.getText().isEmpty()) {
                String mes = "[" + staff.getName() + " - " +staff.getPosition() + "] " + internalChat.tfChat.getText();

                try {
                    out.writeUTF(mes);
                    internalChat.tfChat.setText("");
                    internalChat.repaint();
                    internalChat.revalidate();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                LoginControl.changeStatusStaff(staff, 0);

                System.exit(0);
            }
        });

        add(topPanel, BorderLayout.NORTH);
        add(asidePanel, BorderLayout.WEST);
        add(showItem, BorderLayout.CENTER);
        add(panelEast, BorderLayout.EAST);
    }

    @Override
    public void getItemClick(Item item) {
        detailRight.updateItem(item);
    }
    @Override
    public void getStaffClick(Staff staff) {
        detailRight.updateStaff(staff);
    }
    @Override
    public void changeTypeShow(String type) {
        remove(showStaff);
        add(showItem, BorderLayout.CENTER);
        showItem.showItem(type);
        showItem.setVisible(true);
        showItem.revalidate();
        showItem.repaint();
    }
    @Override
    public void sendJoinTableToServer(String table) {

    }
    @Override
    public void setTableNowToBillDetails(Tables table, Bill bill) {
        detailRight.billDetail(table, bill);
    }
    @Override
    public void insert(Tables table, Bill bill) {
        detailRight.billDetail(table, bill);
    }
    @Override
    public void updateShow() {
        showItem.showItem("all");
        showItem.showTable();
    }
    @Override
    public void loadShow(String type) {
        if (type.equals("item")) {
            showItem.showItem("all");
            showItem.showTable();
        } else if (type.equals("staff")) {
            showStaff.loadStaff();
        }
    }
    @Override
    public void choiceTable(Tables table) {

    }
    @Override
    public void changeBill() {
        try {
            out.writeUTF("22*change*status*bill*22");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
