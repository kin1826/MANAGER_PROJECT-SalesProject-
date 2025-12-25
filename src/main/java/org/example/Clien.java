package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

public class Clien extends JFrame {
    private JPanel panelBan;
    private JPanel panelMain;
    private JPanel panelTimKiem;
    private JPanel panelKetQua;
    private JPanel panelFooter;
    private JTextField txtTimKiem;
    private JPanel panelMonAn;
    private JLabel lblTongSoLuong;
    private JLabel lblTongTien;
    private JButton btnLuu;

    private String banHienTai = null;
    private final Map<String, List<Mon>> donHangMap = new HashMap<>();
    private final List<String> danhSachMon = Arrays.asList(
            "Trà sữa", "Trà đào", "Cà phê sữa", "Cà phê đen", "Bạc xỉu",
            "Sinh tố bơ", "Sinh tố xoài", "Nước cam", "Kem vani", "Kem socola",
            "Bánh mì", "Bánh ngọt", "Mì ý", "Khoai tây chiên", "Pizza mini"
    );

    public Clien() {
        setTitle("Quản Lý Quán Nước - Giao Diện Dọc");
        setSize(400, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        panelBan = new JPanel(new GridLayout(0, 3, 10, 10));
        for (int i = 1; i <= 30; i++) {
            JButton btn = new JButton("Bàn " + i);
            btn.setPreferredSize(new Dimension(100, 80));
            String tenBan = String.valueOf(i);
            btn.addActionListener(e -> chonBan(tenBan));
            panelBan.add(btn);
        }

        JScrollPane scrollBan = new JScrollPane(panelBan);
        add(scrollBan, BorderLayout.CENTER);

        panelMain = new JPanel();
        panelMain.setLayout(new BoxLayout(panelMain, BoxLayout.Y_AXIS));
        panelMain.setVisible(false);
        add(panelMain, BorderLayout.SOUTH);

        taoGiaoDienChiTiet();
    }

    private void taoGiaoDienChiTiet() {
        panelTimKiem = new JPanel(new BorderLayout());
        txtTimKiem = new JTextField();
        JButton btnTim = new JButton("Tìm");
        btnTim.addActionListener(e -> locMon());
        panelTimKiem.add(txtTimKiem, BorderLayout.CENTER);
        panelTimKiem.add(btnTim, BorderLayout.EAST);

        panelMonAn = new JPanel(new GridLayout(0, 1, 5, 5));
        panelKetQua = new JPanel(new BorderLayout());
        panelKetQua.add(panelMonAn, BorderLayout.CENTER);

        panelFooter = new JPanel(new BorderLayout());
        JPanel tongPanel = new JPanel(new GridLayout(2, 1));
        lblTongSoLuong = new JLabel("Số lượng: 0", JLabel.CENTER);
        lblTongTien = new JLabel("Tổng tiền: 0đ", JLabel.CENTER);
        lblTongSoLuong.setFont(new Font("Arial", Font.BOLD, 14));
        tongPanel.add(lblTongSoLuong);
        tongPanel.add(lblTongTien);

        btnLuu = new JButton("Lưu món");
        btnLuu.addActionListener(e -> moBangChinhSua());
        panelFooter.add(tongPanel, BorderLayout.CENTER);
        panelFooter.add(btnLuu, BorderLayout.EAST);

        panelMain.add(panelTimKiem);
        panelMain.add(panelKetQua);
        panelMain.add(panelFooter);
    }

    private void chonBan(String tenBan) {
        this.banHienTai = tenBan;
        panelMain.setVisible(true);
        panelMonAn.removeAll();
        panelMonAn.revalidate();
        panelMonAn.repaint();
        lblTongSoLuong.setText("Số lượng: 0");
        lblTongTien.setText("Tổng tiền: 0đ");
    }

    private void locMon() {
        String tuKhoa = txtTimKiem.getText().trim().toLowerCase();
        panelMonAn.removeAll();
        for (String mon : danhSachMon) {
            if (mon.toLowerCase().contains(tuKhoa)) {
                JButton btnMon = new JButton(mon);
                btnMon.addActionListener(e -> themMon(mon));
                panelMonAn.add(btnMon);
            }
        }
        panelMonAn.revalidate();
        panelMonAn.repaint();
    }

    private void themMon(String tenMon) {
        String slStr = JOptionPane.showInputDialog(this, "Nhập số lượng cho: " + tenMon);
        try {
            int sl = Integer.parseInt(slStr);
            if (sl <= 0) return;

            List<Mon> ds = donHangMap.getOrDefault(banHienTai, new ArrayList<>());
            ds.add(new Mon(tenMon, sl));
            donHangMap.put(banHienTai, ds);
            capNhatThongKe();
        } catch (Exception ignored) {}
    }

    private void capNhatThongKe() {
        List<Mon> ds = donHangMap.getOrDefault(banHienTai, new ArrayList<>());
        int tongSL = 0;
        int tongTien = 0;
        for (Mon m : ds) {
            tongSL += m.soLuong;
            tongTien += m.soLuong * 10000; // giả sử giá 10k mỗi món
        }
        lblTongSoLuong.setText("Số lượng: " + tongSL);
        lblTongTien.setText("Tổng tiền: " + tongTien + "đ");
    }

    private void moBangChinhSua() {
        List<Mon> ds = donHangMap.getOrDefault(banHienTai, new ArrayList<>());
        if (ds.isEmpty()) return;

        JPanel panel = new JPanel(new GridLayout(ds.size(), 3, 5, 5));
        List<JTextField> fields = new ArrayList<>();

        for (Mon mon : ds) {
            panel.add(new JLabel(mon.tenMon));
            JTextField tf = new JTextField(String.valueOf(mon.soLuong));
            fields.add(tf);
            JButton xoa = new JButton("Xoá");
            xoa.addActionListener(e -> {
                ds.remove(mon);
                moBangChinhSua();
            });
            panel.add(tf);
            panel.add(xoa);
        }

        int result = JOptionPane.showConfirmDialog(this, panel, "Chỉnh sửa đơn bàn " + banHienTai,
                JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            for (int i = 0; i < ds.size(); i++) {
                try {
                    int newSL = Integer.parseInt(fields.get(i).getText().trim());
                    ds.get(i).soLuong = newSL;
                } catch (Exception ignored) {}
            }
            capNhatThongKe();
        }
    }

    static class Mon {
        String tenMon;
        int soLuong;

        public Mon(String tenMon, int soLuong) {
            this.tenMon = tenMon;
            this.soLuong = soLuong;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Clien().setVisible(true));
    }
}