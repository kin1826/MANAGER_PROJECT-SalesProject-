package GUI.CLIENT;

import FUNCTION.ActionClick;
import FUNCTION.LoginControl;
import FUNCTION.ShowItemControl;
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

public class ClientInterface extends JFrame implements ActionClick {
    JPanel panelCenter = new JPanel();
    JPanel panelBottom = new JPanel();
    JButton btnOrder = new JButton("Order");
    JButton btnChat = new JButton("Tin nhắn");
    JButton btnInfor = new JButton("Cá nhân");

    TablePanel tablePanel;
    DetailTable detailTable;
    OrderPanel orderPanel;
    ChatPanel chatPanel;
    InforPanel inforPanel;

    Socket socket;
    DataOutputStream out;
    DataInputStream in;

    Tables tableNow;

    private boolean isReadMes = false;
    private boolean isReceiveMes = false;

    public boolean isReadMes() {
        return isReadMes;
    }

    public void setReadMes(boolean readMes) {
        isReadMes = readMes;
    }

    public boolean isReceiveMes() {
        return isReceiveMes;
    }

    public void setReceiveMes(boolean receiveMes) {
        isReceiveMes = receiveMes;
    }

    public ClientInterface(Staff staff) throws IOException {
        setTitle("Order");
        setSize(400, 800);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        panelCenter.setLayout(new BorderLayout(5, 5));

        try {
            socket = new Socket("localhost", 8888);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        tablePanel = new TablePanel(this, staff);
        detailTable = new DetailTable(this);
        orderPanel = new OrderPanel(this);
        chatPanel = new ChatPanel();
        inforPanel = new InforPanel(staff);

        out = new DataOutputStream(socket.getOutputStream());
        in = new DataInputStream(socket.getInputStream());

        out.writeUTF(staff.getName());

        new Thread(() -> {
            try {
                while (true) {
                    String mes = in.readUTF();
                    if (mes.equals("11*table*join*12") || mes.equals("11*table*leave*12")) {
                        tablePanel.showTable();
                        repaint();
                        revalidate();
                    } else if (mes.equals("22*change*status*bill*23")) {
                        tablePanel.showTable();
                    } else {
                        setReceiveMes(true);
                        showNotiChat();
                        SwingUtilities.invokeLater(() -> {
                            chatPanel.taText.append("\n" + mes);
                            chatPanel.repaint();
                            chatPanel.revalidate();
                        });
                    }

                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();

        panelBottom.setLayout(new GridLayout(1, 3, 20, 20));
        panelBottom.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        panelBottom.setBackground(Color.lightGray);
        btnOrder.setBackground(new Color(0, 175, 0));
        btnChat.setBackground(new Color(168, 168, 168));
        btnInfor.setBackground(new Color(168, 168, 168));
        panelBottom.add(btnOrder);
        panelBottom.add(btnChat);
        panelBottom.add(btnInfor);

        btnOrder.addActionListener(e -> {
            remove(chatPanel);
            remove(inforPanel);
            add(panelCenter, BorderLayout.CENTER);
            btnOrder.setBackground(new Color(0, 175, 0));
            btnChat.setBackground(new Color(168, 168, 168));
            btnInfor.setBackground(new Color(168, 168, 168));
            setReadMes(false);
            repaint();
            revalidate();
        });
        btnChat.addActionListener(e -> {
            remove(panelCenter);
            remove(inforPanel);
            add(chatPanel, BorderLayout.CENTER);
            btnOrder.setBackground(new Color(168, 168, 168));
            btnChat.setBackground(new Color(0, 175, 0));
            btnInfor.setBackground(new Color(168, 168, 168));
            setReadMes(true);
            repaint();
            revalidate();
        });
        btnInfor.addActionListener(e -> {
            remove(panelCenter);
            remove(chatPanel);
            add(inforPanel, BorderLayout.CENTER);
            btnOrder.setBackground(new Color(168, 168, 168));
            btnChat.setBackground(new Color(168, 168, 168));
            btnInfor.setBackground(new Color(0, 175, 0));
            setReadMes(false);
            repaint();
            revalidate();
        });

        detailTable.btnBack.addActionListener(e -> {
            panelCenter.remove(detailTable);
            panelCenter.add(tablePanel, BorderLayout.CENTER);
            ShowItemControl.changeStatusTable(tableNow, 1);
            try {
                out.writeUTF("11*table*leave*11");
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            revalidate();
            repaint();
        });
        detailTable.btnOrder.addActionListener(e -> {
            panelCenter.remove(detailTable);
            panelCenter.add(orderPanel, BorderLayout.CENTER);
            revalidate();
            repaint();
            orderPanel.showItem("all");
        });
        orderPanel.btnBack.addActionListener(e -> {
            panelCenter.remove(orderPanel);
            panelCenter.add(detailTable, BorderLayout.CENTER);
            revalidate();
            repaint();
        });

        chatPanel.btnSend.addActionListener(e -> {
            if (!chatPanel.tfChat.getText().isEmpty()) {
                String mes = "[" + staff.getName() + " - " +staff.getPosition() + "] " + chatPanel.tfChat.getText();

                try {
                    out.writeUTF(mes);
                    chatPanel.tfChat.setText("");
                    chatPanel.repaint();
                    chatPanel.revalidate();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                if (tableNow != null && tableNow.getStatus() == 2) {
                    ShowItemControl.changeStatusTable(tableNow, 1);
                }

                LoginControl.changeStatusStaff(staff, 0);

                System.exit(0);
            }
        });

        panelCenter.add(tablePanel, BorderLayout.CENTER);

        add(panelCenter, BorderLayout.CENTER);
        add(panelBottom, BorderLayout.SOUTH);
    }

    private void showNotiChat() {
        if (this.isReceiveMes && !this.isReadMes) {
            btnChat.setText("Tin nhắn 🔴");
        }
    }

    @Override
    public void getItemClick(Item item) {
    }
    @Override
    public void getStaffClick(Staff staff) {
    }
    @Override
    public void changeTypeShow(String type) {
    }
    @Override
    public void sendJoinTableToServer(String table) {

    }
    @Override
    public void setTableNowToBillDetails(Tables table, Bill bill) {
        detailTable.billDetail(table, bill);
        panelCenter.remove(tablePanel);
        panelCenter.add(detailTable, BorderLayout.CENTER);
        orderPanel.setBill(bill);
        orderPanel.setTables(table);
        tableNow = table;
        ShowItemControl.changeStatusTable(table, 2);
        try {
            out.writeUTF("11*table*join*11");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        revalidate();
        repaint();
    }
    @Override
    public void insert(Tables table, Bill bill) {
        detailTable.billDetail(table, bill);
    }
    @Override
    public void updateShow() {

    }
    @Override
    public void loadShow(String type) {

    }
    @Override
    public void choiceTable(Tables table) {

    }
    @Override
    public void changeBill() {

    }
}
