package GUI.CLIENT;

import FUNCTION.LoginControl;
import Hibernate.Staff;
import LIB.PasswordLib;
import LIB.WrapLayout;

import javax.swing.*;
import java.awt.*;
import java.util.logging.Logger;

public class InforPanel extends JPanel {
    JLabel lbTitle;
    JPanel panelCenter = new JPanel();
    JLabel lbName = new JLabel("Họ và tên");
    JLabel lbPhone = new JLabel("Số điện thoại");
    JLabel lbSex = new JLabel("Giới tính");
    JLabel lbPosition = new JLabel("Vị trí");
    JLabel lbNaneLogin = new JLabel("Tên đăng nhập");
    JTextField tfName = new JTextField();
    JTextField tfPhone = new JTextField();
    JTextField tfSex = new JTextField();
    JTextField tfPosition = new JTextField();
    JTextField tfNaneLogin = new JTextField();
    JButton btnChangePass = new JButton("Đổi mật khẩu");

    public InforPanel(Staff staff) {
        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        lbTitle = new JLabel("Cá nhân", SwingConstants.CENTER);
        lbTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
        lbTitle.setPreferredSize(new Dimension(0, 50));
        lbTitle.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        panelCenter.setLayout(new GridLayout(18, 1, 10, 10));
        panelCenter.add(lbName);
        panelCenter.add(tfName);
        panelCenter.add(lbPhone);
        panelCenter.add(tfPhone);
        panelCenter.add(lbSex);
        panelCenter.add(tfSex);
        panelCenter.add(lbPosition);
        panelCenter.add(tfPosition);
        panelCenter.add(lbNaneLogin);
        panelCenter.add(tfNaneLogin);
        panelCenter.add(btnChangePass);
        panelCenter.add(new Label("* Bạn không được tự ý thay đổi thông tin"));

        tfName.setText(staff.getName());
        tfPhone.setText(staff.getPhone());
        tfSex.setText(staff.getSex());
        tfPosition.setText(staff.getPosition());
        tfNaneLogin.setText(staff.getName_login());

        setupTextFields(tfName);
        setupTextFields(tfPhone);
        setupTextFields(tfSex);
        setupTextFields(tfPosition);
        setupTextFields(tfNaneLogin);

        btnChangePass.addActionListener(e -> {
            JPanel panelChangePass = new JPanel();
            panelChangePass.setLayout(new BoxLayout(panelChangePass, BoxLayout.Y_AXIS));
            JTextField tfLassPass = new JTextField();
            JTextField tfNewPass = new JTextField();
            panelChangePass.add(new JLabel("Nhập mật khẩu cũ"));
            panelChangePass.add(tfLassPass);
            panelChangePass.add(new JLabel("Nhập mật khẩu mới"));
            panelChangePass.add(tfNewPass);

            int result = JOptionPane.showConfirmDialog(
                    null,
                    panelChangePass,
                    "Đổi mật khẩu",
                    JOptionPane.OK_CANCEL_OPTION
            );

            if (result == JOptionPane.OK_OPTION) {
                if (staff.getPass() != null) {
                    if (PasswordLib.check(tfLassPass.getText(), staff.getPass())) {
                        if (!tfNewPass.getText().trim().isEmpty()) {
                            LoginControl.changePass(staff, tfNewPass.getText());
                        } else JOptionPane.showMessageDialog(null, "Không để mật khẩu trống");
                    } else {
                        JOptionPane.showMessageDialog(null, "Mật khẩu cũ không đúng");
                    }
                } else JOptionPane.showMessageDialog(null, "Bạn chưa có tài khoản, vui lòng đăng kí");
            }
        });

        add(lbTitle, BorderLayout.NORTH);
        add(panelCenter, BorderLayout.CENTER);
    }

    public void setupTextFields(JTextField tf) {
        tf.setEditable(false);
        tf.setFocusable(false);
        tf.setBackground(Color.WHITE);
        tf.setForeground(Color.BLACK);
    }
}
