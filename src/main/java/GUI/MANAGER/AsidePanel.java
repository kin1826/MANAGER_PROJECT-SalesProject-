package GUI.MANAGER;

import FUNCTION.ActionClick;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AsidePanel extends JPanel {
    JButton btnFood;
    JButton btnDrink;
    JButton btnOthers;
    JButton btnAll;

    JButton btnStaff;
    JButton btnFinance;

    JLabel lbTime;

    ActionClick actionClick;

    public AsidePanel(ActionClick actionClick) {
        this.actionClick = actionClick;
        setLayout(new GridLayout(7, 1, 10, 10));
        setPreferredSize(new Dimension(120, 0));
        setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 0));

        btnFood = new JButton("Đồ ăn");
        btnDrink = new JButton("Đồ uống");
        btnOthers = new JButton("Khác");
        btnAll = new JButton("Tất cả");

        btnStaff = new JButton("Nhân viên");
        btnFinance = new JButton("Tài chính");

        lbTime = new JLabel();
        lbTime.setFont(new Font("Arial", Font.BOLD, 20));
        lbTime.setForeground(Color.BLACK);
        lbTime.setHorizontalAlignment(SwingConstants.CENTER);
        lbTime.setHorizontalTextPosition(SwingConstants.CENTER);

        setupButtons(btnFood);
        setupButtons(btnDrink);
        setupButtons(btnOthers);
        setupButtons(btnAll);
        setupButtons(btnStaff);
        setupButtons(btnFinance);

        btnFood.addActionListener(e -> {
            if (actionClick != null) {
                actionClick.changeTypeShow("food");
            }
        });
        btnDrink.addActionListener(e -> {
            if (actionClick != null) {
                actionClick.changeTypeShow("drink");
            }
        });
        btnOthers.addActionListener(e -> {
            if (actionClick != null) {
                actionClick.changeTypeShow("other");
            }
        });
        btnAll.addActionListener(e -> {
            if (actionClick != null) {
                actionClick.changeTypeShow("all");
            }
        });

        changeType("order");

        Timer timer = new Timer(1000, e -> {
            String dateTime = "<html>" +
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) +
                    "<br>" +
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")) +
                    "</html>";
            lbTime.setText(dateTime);
        });
        timer.start();
        add(lbTime);
    }

    public void changeType(String type) {
        removeAll();
        if (type.equals("order")) {
            add(btnFood);
            add(btnDrink);
            add(btnOthers);
            add(btnAll);
            add(lbTime);
        } else if (type.equals("manager")) {
            add(btnFood);
            add(btnDrink);
            add(btnOthers);
            add(btnAll);
            add(btnStaff);
            add(btnFinance);
            add(lbTime);
        }
        repaint();
        revalidate();
    }

    private void setupButtons(JButton btn) {
        btn.setPreferredSize(new Dimension(0, 60));
    }

    private String getTimeNow() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss"); // Định dạng
        return now.format(formatter);
    }
}
