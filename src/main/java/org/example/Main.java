package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

public class Main extends JFrame {
    private JTextField txtTimKiem;
    private JTextArea textDonHang;
    private JLabel labelBanHienTai;
    private String banHienTai = "0";
    private Map<String, StringBuilder> donHangMap = new HashMap<>();
    private Map<String, JButton> banButtons = new HashMap<>();
    private JPanel panelMonAn;

    private final List<String> danhSachMon = Arrays.asList(
            "Trà sữa", "Trà đào", "Cà phê sữa", "Cà phê đen", "Bạc xỉu",
            "Sinh tố bơ", "Sinh tố xoài", "Nước cam", "Kem vani", "Kem socola",
            "Bánh mì", "Bánh ngọt", "Mì ý", "Khoai tây chiên", "Pizza mini"
    );

    public Main() {
        setTitle("Quản Lý Quán Nước");
        setSize(1300, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ======= TRÊN CÙNG: THANH TÌM KIẾM =======
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtTimKiem = new JTextField(30);
        JButton btnTim = new JButton("Tìm món");
        btnTim.addActionListener(e -> locMonAn());
        topPanel.add(new JLabel("Tìm món:"));
        topPanel.add(txtTimKiem);
        topPanel.add(btnTim);
        add(topPanel, BorderLayout.NORTH);

        // ======= TRÁI: CÁC NÚT LOẠI MÓN =======
        JPanel panelLoai = new JPanel(new GridLayout(3, 1, 10, 10));
        panelLoai.setPreferredSize(new Dimension(120, 0));
        String[] loaiMon = {"Đồ ăn", "Nước", "Kem"};
        for (String loai : loaiMon) {
            JButton btnLoai = new JButton(loai);
            btnLoai.addActionListener(e -> locMonAnTheoLoai(loai));
            panelLoai.add(btnLoai);
        }
        add(panelLoai, BorderLayout.WEST);

        // ======= GIỮA: DANH SÁCH MÓN ĂN =======
        panelMonAn = new JPanel(new GridLayout(3, 5, 10, 10));
        hienThiTatCaMon();
        JScrollPane scrollMon = new JScrollPane(panelMonAn);
        add(scrollMon, BorderLayout.CENTER);

        // ======= PHẢI: ĐƠN HÀNG + NÚT =======
        JPanel panelDon = new JPanel(new BorderLayout());
        panelDon.setPreferredSize(new Dimension(320, 0));
        JLabel labelDon = new JLabel("ĐƠN HÀNG", SwingConstants.CENTER);
        labelDon.setFont(new Font("Arial", Font.BOLD, 18));

        textDonHang = new JTextArea();
        textDonHang.setEditable(false);
        textDonHang.setFont(new Font("Monospaced", Font.PLAIN, 14));

        labelBanHienTai = new JLabel("Bàn hiện tại: " + banHienTai, SwingConstants.CENTER);
        labelBanHienTai.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel nutPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        JButton btnXoa = new JButton("Xoá");
        JButton btnLuu = new JButton("Lưu đơn");
        JButton btnLuuIn = new JButton("Lưu & In");
        JButton btnThanhToan = new JButton("Thanh toán");
        nutPanel.add(btnXoa);
        nutPanel.add(btnLuu);
        nutPanel.add(btnLuuIn);
        nutPanel.add(btnThanhToan);

        panelDon.add(labelDon, BorderLayout.NORTH);
        panelDon.add(new JScrollPane(textDonHang), BorderLayout.CENTER);
        panelDon.add(labelBanHienTai, BorderLayout.SOUTH);
        panelDon.add(nutPanel, BorderLayout.SOUTH);
        add(panelDon, BorderLayout.EAST);

        // ======= DƯỚI: THANH BÀN TO & GẦN =======
        JPanel panelBan = new JPanel();
        panelBan.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
        for (int i = 0; i <= 30; i++) {
            String tenBan = String.valueOf(i);
            JButton btnBan = new JButton(tenBan);
            btnBan.setPreferredSize(new Dimension(60, 50));
            banButtons.put(tenBan, btnBan);

            btnBan.addActionListener(e -> {
                banHienTai = tenBan;
                labelBanHienTai.setText("Bàn hiện tại: " + banHienTai);
                textDonHang.setText(donHangMap.getOrDefault(banHienTai, new StringBuilder()).toString());
            });

            panelBan.add(btnBan);
        }

        JScrollPane scrollBan = new JScrollPane(panelBan,
                JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollBan.setPreferredSize(new Dimension(0, 70));
        add(scrollBan, BorderLayout.SOUTH);
    }

    private void hienThiTatCaMon() {
        panelMonAn.removeAll();
        for (String mon : danhSachMon) {
            panelMonAn.add(taoPanelMon(mon));
        }
        panelMonAn.revalidate();
        panelMonAn.repaint();
    }

    private JPanel taoPanelMon(String tenMon) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(120, 140));
        panel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JLabel lblAnh = new JLabel("ẢNH", SwingConstants.CENTER); // Vị trí chèn ảnh
        lblAnh.setPreferredSize(new Dimension(120, 80));
        lblAnh.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        panel.add(lblAnh, BorderLayout.CENTER);

        JLabel lblTen = new JLabel(tenMon, SwingConstants.CENTER);
        panel.add(lblTen, BorderLayout.SOUTH);

        panel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                themMon(tenMon);
            }
        });

        return panel;
    }

    private void themMon(String tenMon) {
        if (banHienTai == null) {
            JOptionPane.showMessageDialog(this, "Chọn bàn trước!");
            return;
        }

        JTextField txtSL = new JTextField();
        JTextField txtGC = new JTextField();
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.add(new JLabel("Số lượng:"));
        panel.add(txtSL);
        panel.add(new JLabel("Ghi chú:"));
        panel.add(txtGC);

        int result = JOptionPane.showConfirmDialog(this, panel,
                "Thêm món: " + tenMon, JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                int sl = Integer.parseInt(txtSL.getText().trim());
                String ghiChu = txtGC.getText().trim();

                StringBuilder dh = donHangMap.getOrDefault(banHienTai, new StringBuilder());
                dh.append(sl).append(" x ").append(tenMon);
                if (!ghiChu.isEmpty()) dh.append(" (").append(ghiChu).append(")");
                dh.append("\n");
                donHangMap.put(banHienTai, dh);
                textDonHang.setText(dh.toString());

                banButtons.get(banHienTai).setBackground(Color.ORANGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Số lượng không hợp lệ!");
            }
        }
    }

    private void locMonAn() {
        String tuKhoa = txtTimKiem.getText().trim().toLowerCase();
        panelMonAn.removeAll();
        for (String mon : danhSachMon) {
            if (mon.toLowerCase().contains(tuKhoa)) {
                panelMonAn.add(taoPanelMon(mon));
            }
        }
        panelMonAn.revalidate();
        panelMonAn.repaint();
    }

    private void locMonAnTheoLoai(String loai) {
        panelMonAn.removeAll();
        for (String mon : danhSachMon) {
            if (loai.equals("Đồ ăn") && (mon.contains("Bánh") || mon.contains("Mì") || mon.contains("Khoai") || mon.contains("Pizza")))
                panelMonAn.add(taoPanelMon(mon));
            else if (loai.equals("Nước") && (mon.contains("Trà") || mon.contains("Cà phê") || mon.contains("Nước") || mon.contains("Sinh tố")))
                panelMonAn.add(taoPanelMon(mon));
            else if (loai.equals("Kem") && mon.contains("Kem"))
                panelMonAn.add(taoPanelMon(mon));
        }
        panelMonAn.revalidate();
        panelMonAn.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}