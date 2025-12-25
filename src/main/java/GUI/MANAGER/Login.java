package GUI.MANAGER;

import FUNCTION.LoginControl;
import GUI.CLIENT.ClientInterface;
import Hibernate.HibernateUtil;
import Hibernate.Staff;
import LIB.PasswordLib;
import org.hibernate.Session;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.IOException;

public class Login extends JFrame {
    JLabel lbIMG;
    JPanel panelPass;

    JPanel panelLogin;
    JLabel lbTitle = new JLabel();
    JLabel lbUsername;
    JLabel lbPassword;
    JTextField tfUsername;
    JPasswordField tfPassword;
    JButton btnGoToCreate = new JButton("Tạo tài khoản");
    JButton btnLogin = new JButton("Đăng nhập");
    JButton btnGoToLogin = new JButton("Đăng nhập");
    JButton btnCreate = new JButton("Tạo");
    JButton btnSeePassword;

    public Login() {
        setSize(400, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Login");
        setLayout(new BorderLayout(5, 5));

        panelLogin = new JPanel();
        panelLogin.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        setup();
        showLogin();

        repaint();
        revalidate();
    }

    public void setup() {
        lbTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        lbTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        lbTitle.setHorizontalAlignment(SwingConstants.CENTER);

        lbUsername = new JLabel("Tên đăng nhập");
        lbPassword = new JLabel("Mật khẩu");

        tfUsername = new JTextField();
        tfPassword = new JPasswordField();
        btnSeePassword = new JButton("👁");
        btnSeePassword.setPreferredSize(new Dimension(50, 30));

        panelPass = new JPanel(new BorderLayout(5, 5));
        panelPass.add(tfPassword, BorderLayout.CENTER);
        panelPass.add(btnSeePassword, BorderLayout.EAST);

        panelLogin.setLayout(new GridLayout(8, 1, 5, 5));
        panelLogin.add(lbTitle);
        panelLogin.add(lbUsername);
        panelLogin.add(tfUsername);
        panelLogin.add(lbPassword);
        panelLogin.add(panelPass);
    }

    public void showLogin() {
        panelLogin.remove(btnCreate);
        panelLogin.remove(btnGoToLogin);

        lbTitle.setText("Đăng nhập");

        panelLogin.add(btnLogin);
        panelLogin.add(btnGoToCreate);

        btnLogin.addActionListener(e -> {
            if (LoginControl.checkLogin(tfUsername.getText(), tfPassword.getText())) {
                JOptionPane.showMessageDialog(null, "Đăng nhập thành công");

                SwingUtilities.invokeLater(() -> {
                    Staff staff = LoginControl.getStaff(tfUsername.getText());
                    if (staff != null && (staff.getPosition().equals("admin") || staff.getPosition().equals("Manager"))) {
                        try {
                            new ServerInterface(staff).setVisible(true);
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                    } else {
                        try {
                            new ClientInterface(staff).setVisible(true);
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                    }
                });
                this.dispose();
            } else JOptionPane.showMessageDialog(null, "Đăng nhập thất bại, Kiểm tra thông tin hoặc bạn không có quyền đăng nhập");
        });
        btnGoToCreate.addActionListener(e -> {
            showCreate();
        });

        add(lbIMG = new JLabel(), BorderLayout.NORTH);
        add(panelLogin, BorderLayout.SOUTH);

        repaint();
        revalidate();
    }

    public void showCreate() {
        lbTitle.setText("Tạo tài khoản");

        panelLogin.remove(btnLogin);
        panelLogin.remove(btnGoToCreate);

        panelLogin.add(btnCreate);
        panelLogin.add(btnGoToLogin);

        btnCreate.addActionListener(e -> {
            LoginControl.createStaffHaveNameLogin(tfUsername.getText(), tfPassword.getText());
            showLogin();
            tfUsername.setText("");
            tfPassword.setText("");
        });
        btnGoToLogin.addActionListener(e -> {
            showLogin();
        });

        add(lbIMG = new JLabel(), BorderLayout.NORTH);
        add(panelLogin, BorderLayout.SOUTH);

        repaint();
        revalidate();
    }
}
