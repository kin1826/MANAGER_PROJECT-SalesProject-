package GUI.MANAGER;

import FUNCTION.ActionClick;
import FUNCTION.DetailRightControl;
import FUNCTION.ShowItemControl;
import Hibernate.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.Objects;

public class DetailRight extends JPanel {
    JLabel lbTitle = new JLabel();
    JPanel panelCenter;
    JPanel panelBottom;

    //button shared
    JButton btnDelete;
    JButton btnEdit;
    JButton btnSave;

    //add new item
    JLabel lbIMG;
    JLabel lbNameItem;
    JLabel lbTypeItem;
    JLabel lbQuantityItem;
    JLabel lbPriceItem;
    JLabel lbOdPriceItem;
    JTextField tfNameItem;
    JComboBox<String> tfTypeItem;
    JSpinner tfQuantity = new JSpinner();
    JTextField tfPriceItem;
    JTextField tfOdPriceItem;
    JPanel panelIMG;
    private byte[] imgChoice;
    String[] listType;

    //order
    private int sumBill;
    JLabel lbSum = new JLabel();
    JButton btnProvi;
    JButton btnPrintBill;
    JButton btnCancelBill;
    JButton btnDoneBill;

    //staff
    JLabel lbNameStaff = new JLabel("Họ và tên");
    JLabel lbPhone = new JLabel("Số điện thoại");
    JLabel lbSex = new JLabel("Giới tính");
    JLabel lbPositon = new JLabel("Vị trí");
    JLabel lbNameLogin = new JLabel("Tên đăng nhập");
    JTextField tfNameStaff = new JTextField();
    JTextField tfPhone = new JTextField();
    JComboBox<String> tfSex;
    JComboBox<String> tfPosition;
    JTextField tfNameLogin = new JTextField();
    JButton btnChangePass = new JButton("Đổi mật khẩu");
    String[] sexList;
    String[] positionList;

    private String curType;

    ActionClick actionClick;

    public DetailRight(JFrame frame, ActionClick actionClick) {
        this.actionClick = actionClick;
        setPreferredSize(new Dimension(250, 0));
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 10));

        lbTitle.setHorizontalAlignment(SwingConstants.CENTER);

        listType = new String[]{"Đồ ăn", "Thức uống", "Khác"};

        panelCenter = new JPanel();
        panelCenter.setLayout(new BoxLayout(panelCenter, BoxLayout.Y_AXIS));

        lbIMG = new JLabel("Chọn ảnh");
        lbIMG.setPreferredSize(new Dimension(150, 150));
        lbIMG.setMaximumSize(new Dimension(150, 150));
        lbIMG.setHorizontalAlignment(SwingConstants.CENTER);
        lbIMG.setVerticalAlignment(SwingConstants.CENTER);
        lbIMG.setOpaque(true);
        lbIMG.setBackground(Color.GRAY);

        panelIMG = new JPanel();
        panelIMG.setMaximumSize(new Dimension(150, 150)); // giữ panel ảnh không bị kéo
        panelIMG.setLayout(new FlowLayout(FlowLayout.LEFT));
        panelIMG.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelIMG.add(lbIMG);

        lbIMG.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                imgChoice = DetailRightControl.openFileChoiceImage();
                if (imgChoice != null) {
                    Image img = new ImageIcon(imgChoice).getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                    lbIMG.setIcon(new ImageIcon(img));
                }
            }
        });

        btnProvi = new JButton("In tạm tính");
        btnPrintBill = new JButton("In hóa đơn");
        btnCancelBill = new JButton("Hủy đơn");
        btnDoneBill = new JButton("Xác nhận");
        btnCancelBill.setForeground(Color.RED);

        panelBottom = new JPanel();

        defaultDisplay();
    }

    public void loadDetailRight(String type) {
        if (type.equals("addItem")) {
            addItem();
            repaint();
            revalidate();
            this.curType = type;
        }
    }

    public void addItem() {
        panelCenter.removeAll();
        panelBottom.removeAll();

        lbTitle.setText("Thêm món");

        setupmanager();

        btnEdit.setEnabled(false);

        lbIMG.setEnabled(true);
        tfNameItem.setEnabled(true);
        tfQuantity.setEnabled(true);
        tfTypeItem.setEnabled(true);
        tfPriceItem.setEnabled(true);
        tfOdPriceItem.setEnabled(true);
        btnSave.setEnabled(true);
        btnEdit.setEnabled(false);

        tfNameItem.setText("");
        tfTypeItem.setSelectedIndex(0);
        tfPriceItem.setText("");
        tfOdPriceItem.setText("");
        lbIMG.setIcon(null);
        tfQuantity.setValue(0);

        btnSave.addActionListener(e -> {
            if (checkBeforeInsert()) {
                if (curType.equals("addItem")) {
                    String type = Objects.requireNonNull(tfTypeItem.getSelectedItem()).toString();
                    type = switch (type) {
                        case "Đồ ăn" -> "food";
                        case "Thức uống" -> "drink";
                        case "Khác" -> "other";
                        default -> type;
                    };
                    int odPrice = Integer.parseInt(tfOdPriceItem.getText());
                    int price = Integer.parseInt(tfPriceItem.getText());
                    DetailRightControl.insertNewItem(tfNameItem.getText(), type, (int) tfQuantity.getValue(), odPrice, price, imgChoice);

                    actionClick.loadShow("item");
                    imgChoice = null;
                }

            }
        });

        add(lbTitle, BorderLayout.NORTH);
        add(panelCenter, BorderLayout.CENTER);
        add(panelBottom, BorderLayout.SOUTH);
    }

    public void updateItem(Item item) {
        panelCenter.removeAll();
        panelBottom.removeAll();

        setupmanager();

        lbTitle.setText("Sửa món");
        this.curType = "updateItem";

        if (item.getImage() != null) {
            Image img = new ImageIcon(item.getImage()).getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            lbIMG.setIcon(new ImageIcon(img));
        }
        tfNameItem.setText(item.getName());
        tfQuantity.setValue(item.getQuantity());
        tfPriceItem.setText(String.valueOf(item.getPrice()));
        tfOdPriceItem.setText(String.valueOf(item.getOd_price()));
        String typeCur = item.getType();
        typeCur = switch (typeCur) {
            case "food" -> "Đồ ăn";
            case "drink" -> "Thức uống";
            case "other" -> "Khác";
            default -> typeCur;
        };
        tfTypeItem.setSelectedItem(typeCur);

        lbIMG.setEnabled(false);
        tfNameItem.setEnabled(false);
        tfQuantity.setEnabled(false);
        tfTypeItem.setEnabled(false);
        tfPriceItem.setEnabled(false);
        tfOdPriceItem.setEnabled(false);

        btnEdit.setEnabled(true);
        btnSave.setEnabled(false);
        btnEdit.requestFocus();

        btnEdit.addActionListener(e -> {
            lbIMG.setEnabled(true);
            tfNameItem.setEnabled(true);
            tfQuantity.setEnabled(true);
            tfTypeItem.setEnabled(true);
            tfPriceItem.setEnabled(true);
            tfOdPriceItem.setEnabled(true);

            btnSave.setEnabled(true);
            btnEdit.setEnabled(false);  // tắt edit khi đang chỉnh sửa
        });

        btnSave.addActionListener(e -> {
            if (curType.equals("updateItem")) {
                String type = Objects.requireNonNull(tfTypeItem.getSelectedItem()).toString();
                type = switch (type) {
                    case "Đồ ăn" -> "food";
                    case "Thức uống" -> "drink";
                    case "Khác" -> "other";
                    default -> type;
                };
                int odPrice = Integer.parseInt(tfOdPriceItem.getText());
                int price = Integer.parseInt(tfPriceItem.getText());
                DetailRightControl.updateItem(item.getId_item(), tfNameItem.getText(), type, (int) tfQuantity.getValue(), odPrice, price, imgChoice);

                actionClick.loadShow("item");
                imgChoice = null;
            }

        });

        btnDelete.addActionListener(e -> {
            if (curType.equals("updateItem")) {
                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Bạn có chắc chắn muốn xóa món này không?",
                        "Xác nhận xóa",
                        JOptionPane.YES_NO_OPTION
                );
                if (confirm == JOptionPane.YES_OPTION) {
                    DetailRightControl.deleteItem(item.getId_item());
                    actionClick.loadShow("item");
                }
            }
        });

        add(lbTitle, BorderLayout.NORTH);
        add(panelCenter, BorderLayout.CENTER);
        add(panelBottom, BorderLayout.SOUTH);
    }

    public void billDetail(Tables tables, Bill bill) {
        lbTitle.setText("Chi tiết bàn " + tables.getId_table());
        panelCenter.removeAll();
        panelBottom.removeAll();

        this.sumBill = 0;

        List<Detail> detailList = DetailRightControl.getDetailOfBill(bill);

        for (Detail detail : detailList) {
            JPanel panelDetail = new JPanel(new BorderLayout(10, 10));
            panelDetail.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            panelDetail.setBackground(Color.WHITE);
            panelDetail.setPreferredSize(new Dimension(250, 70));
            panelDetail.setMaximumSize(new Dimension(250, 70));

            JLabel lbImage = new JLabel("ẢNH", SwingConstants.CENTER);
            lbImage.setPreferredSize(new Dimension(60, 60));

            if (detail.getIdItem().getImage() != null) {
                Image img = new ImageIcon(detail.getIdItem().getImage()).getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                lbImage.setIcon(new ImageIcon(img));
            }

            JPanel panelInfo = new JPanel(new GridLayout(2, 1));
            JLabel lbName = new JLabel(detail.getIdItem().getName());
            lbName.setFont(new Font("Arial", Font.BOLD, 14));

            int price = detail.getIdItem().getPrice();
            int quantity = detail.getQuantity();
            int totalPrice = price * quantity;
            this.sumBill += totalPrice;
            lbSum.setText("Tổng tiền: " + String.format("%,d", this.sumBill) + "đ");

            JLabel lbPriceQty = new JLabel(
                    String.format("%,d x %d", price, quantity)
            );
            panelInfo.add(lbName);
            panelInfo.add(lbPriceQty);

            JButton btnDeleteInItem = new JButton("Xóa");
            btnDeleteInItem.setForeground(Color.RED);
            btnDeleteInItem.addActionListener(e -> {
                int confirm = JOptionPane.showConfirmDialog(
                        null,
                        "Bạn có chắc muốn xóa món này không ?",
                        "Xác nhận xóa",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    DetailRightControl.deleteDetail(detail);
                    billDetail(tables, bill);
                }
            });

            panelDetail.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    SpinnerNumberModel model = new SpinnerNumberModel(detail.getQuantity(), 0, 100, 1);
                    JSpinner spinner = new JSpinner(model);

                    int option = JOptionPane.showConfirmDialog(
                            null,
                            spinner,
                            "Sửa số lượng món",
                            JOptionPane.OK_CANCEL_OPTION
                    );

                    if (option == JOptionPane.OK_OPTION) {
                        int newQty = (Integer) spinner.getValue();
                        int currentQty = detail.getQuantity();
                        int stockAvailable = detail.getIdItem().getQuantity();

                        int diff = newQty - currentQty;

                        if (diff != 0) {
                            if (diff > 0) {
                                if (diff <= stockAvailable) {
                                    DetailRightControl.updateQuantityDetail(detail, newQty);
                                    ShowItemControl.reduceQuantity(detail.getIdItem(), diff);
                                    billDetail(tables, bill);
                                } else {
                                    JOptionPane.showMessageDialog(null, "Số lượng không đủ");
                                }
                            } else {
                                DetailRightControl.updateQuantityDetail(detail, newQty);
                                ShowItemControl.reduceQuantity(detail.getIdItem(), diff); // diff âm → sẽ cộng vào kho
                                billDetail(tables, bill);
                            }
                        }



                    }
                }
            });

            panelDetail.add(lbImage, BorderLayout.WEST);
            panelDetail.add(panelInfo, BorderLayout.CENTER);
            panelDetail.add(btnDeleteInItem, BorderLayout.EAST);

            panelCenter.add(panelDetail);
        }

        panelCenter.revalidate();
        panelCenter.repaint();

        //btn
        panelBottom.setLayout(new BorderLayout(10, 10));
        JPanel panelButtons = new JPanel(new GridLayout(2, 2, 10, 10));
        panelButtons.add(btnProvi);
        panelButtons.add(btnPrintBill);
        panelButtons.add(btnCancelBill);
        panelButtons.add(btnDoneBill);
        panelBottom.add(lbSum, BorderLayout.NORTH);
        panelBottom.add(panelButtons, BorderLayout.CENTER);

        btnProvi.addActionListener(e -> {
            new PrintBill(detailList).setVisible(true);
        });
        btnPrintBill.addActionListener(e -> {
            new PrintBill(detailList, this.sumBill).setVisible(true);
        });
        btnCancelBill.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(null,
                    "Bạn có chắc muốn hủy hóa đơn này không?",
                    "Xác nhận hủy",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (result == JOptionPane.YES_OPTION) {
                DetailRightControl.cancelBill(bill, detailList);
                ShowItemControl.changeStatusTable(tables, 0);
                actionClick.updateShow();
                billDetail(tables, bill);
                lbSum.setText("");
            }
            actionClick.changeBill();
        });
        btnDoneBill.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(null,
                    "Xác nhận hóa đơn đã thanh toán",
                    "Xác nhận",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (result == JOptionPane.YES_OPTION) {
                DetailRightControl.doneBill(bill, detailList, sumBill);
                ShowItemControl.changeStatusTable(tables, 0);
                actionClick.updateShow();
                billDetail(tables, bill);
                lbSum.setText("");
            }
            actionClick.changeBill();
        });

        add(lbTitle, BorderLayout.NORTH);
        add(panelCenter, BorderLayout.CENTER);
        add(panelBottom, BorderLayout.SOUTH);

        repaint();
        revalidate();
    }

    public void addStaff() {
        this.curType = "addStaff";
        panelCenter.removeAll();
        panelBottom.removeAll();

        lbTitle.setText("Thêm nhân viên");

        sexList = new String[]{"Nam", "Nữ"};
        tfSex = new JComboBox<>(sexList);
        positionList = new String[]{"Quản lý", "Thu ngân", "Order", "Boy", "Bếp trưởng", "Bếp chính", "Phụ bếp", "Lễ Tân"};
        tfPosition = new JComboBox<>(positionList);

        addLabelAndComponent(lbNameStaff, tfNameStaff);
        addLabelAndComponent(lbPhone, tfPhone);
        addLabelAndComponent(lbSex, tfSex);
        addLabelAndComponent(lbPositon, tfPosition);
        addLabelAndComponent(lbNameLogin, tfNameLogin);

        tfNameStaff.setText("");
        tfPhone.setText("");
        tfSex.setSelectedIndex(0);
        tfPosition.setSelectedIndex(0);
        tfNameLogin.setText("");

        tfNameStaff.setEnabled(true);
        tfPhone.setEnabled(true);
        tfPosition.setEnabled(true);
        tfNameLogin.setEnabled(true);
        tfSex.setEnabled(true);
        btnChangePass.setEnabled(true);

        btnSave.setEnabled(true);
        btnSave.requestFocus();

        panelBottom.setLayout(new GridLayout(1, 3, 10, 10));
        btnDelete = new JButton("Xoá");
        btnEdit = new JButton("Sửa");
        btnSave = new JButton("Lưu");
        btnDelete.setForeground(Color.RED);
        panelBottom.add(btnDelete);
        panelBottom.add(btnEdit);
        panelBottom.add(btnSave);

        btnDelete.setEnabled(false);
        btnEdit.setEnabled(false);

        btnSave.addActionListener(e -> {
            if (this.curType.equals("addStaff")) {
                if (checkStaff()) {
                    String sex = Objects.requireNonNull(tfSex.getSelectedItem()).toString();
                    String position = Objects.requireNonNull(tfPosition.getSelectedItem()).toString();

                    DetailRightControl.addNewStaff(tfNameStaff.getText(), tfPhone.getText(), DetailRightControl.convertSexToEnglish(sex), DetailRightControl.convertPositionToEnglish(position), tfNameLogin.getText());
                    actionClick.loadShow("staff");
                }
            }
        });

        add(lbTitle, BorderLayout.NORTH);
        add(panelCenter, BorderLayout.CENTER);
        add(panelBottom, BorderLayout.SOUTH);

        repaint();
        revalidate();
    }

    public void updateStaff(Staff staff) {
        this.curType = "updateStaff";
        panelCenter.removeAll();
        panelBottom.removeAll();

        lbTitle.setText("Sửa thông tin nhân viên");

        sexList = new String[]{"Nam", "Nữ"};
        tfSex = new JComboBox<>(sexList);
        positionList = new String[]{"Quản lý", "Thu ngân", "Order", "Boy", "Bếp trưởng", "Bếp chính", "Phụ bếp", "Lễ Tân"};
        tfPosition = new JComboBox<>(positionList);

        addLabelAndComponent(lbNameStaff, tfNameStaff);
        addLabelAndComponent(lbPhone, tfPhone);
        addLabelAndComponent(lbSex, tfSex);
        addLabelAndComponent(lbPositon, tfPosition);
        addLabelAndComponent(lbNameLogin, tfNameLogin);
        panelCenter.add(btnChangePass);

        tfNameStaff.setText(staff.getName());
        tfPhone.setText(staff.getPhone());
        tfSex.setSelectedItem(DetailRightControl.convertSexToVietnamese(staff.getSex()));
        tfPosition.setSelectedItem(DetailRightControl.convertPositionToVietnamese(staff.getPosition()));
        tfNameLogin.setText(staff.getName_login());

        tfNameStaff.setEnabled(false);
        tfPhone.setEnabled(false);
        tfPosition.setEnabled(false);
        tfNameLogin.setEnabled(false);
        tfSex.setEnabled(false);
        btnChangePass.setEnabled(false);

        panelBottom.setLayout(new GridLayout(1, 3, 10, 10));
        btnDelete = new JButton("Xoá");
        btnEdit = new JButton("Sửa");
        btnSave = new JButton("Lưu");
        btnDelete.setForeground(Color.RED);
        panelBottom.add(btnDelete);
        panelBottom.add(btnEdit);
        panelBottom.add(btnSave);

        btnDelete.setEnabled(true);
        btnEdit.setEnabled(true);
        btnSave.setEnabled(false);

        btnEdit.addActionListener(e -> {
            if (this.curType.equals("updateStaff")) {
                tfNameStaff.setEnabled(true);
                tfPhone.setEnabled(true);
                tfPosition.setEnabled(true);
                tfNameLogin.setEnabled(true);
                tfSex.setEnabled(true);
                btnChangePass.setEnabled(true);

                btnSave.setEnabled(true);
                btnSave.requestFocus();

                repaint();
                revalidate();
            }
        });

        btnSave.addActionListener(e -> {
            if (this.curType.equals("updateStaff")) {
                if (checkStaff()) {
                    String sex = Objects.requireNonNull(tfSex.getSelectedItem()).toString();
                    String position = Objects.requireNonNull(tfPosition.getSelectedItem()).toString();

                    DetailRightControl.updateStaff(staff, tfNameStaff.getText(), tfPhone.getText(), DetailRightControl.convertSexToEnglish(sex), DetailRightControl.convertPositionToEnglish(position), tfNameLogin.getText());
                    actionClick.loadShow("staff");
                }
            }
        });
        btnDelete.addActionListener(e -> {
            if (this.curType.equals("updateStaff")) {
                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Bạn có chắc chắn muốn xóa nhân viên này không?",
                        "Xác nhận xóa",
                        JOptionPane.YES_NO_OPTION
                );
                if (confirm == JOptionPane.YES_OPTION) {
                    DetailRightControl.deleteStaff(staff);
                    actionClick.loadShow("item");
                }
            }
        });

        add(lbTitle, BorderLayout.NORTH);
        add(panelCenter, BorderLayout.CENTER);
        add(panelBottom, BorderLayout.SOUTH);

        repaint();
        revalidate();
    }

    public void defaultDisplay() {
        panelCenter.removeAll();
        panelBottom.removeAll();

        lbTitle.setText("Vui lòng chọn bàn");

        add(lbTitle, BorderLayout.NORTH);
        add(panelCenter, BorderLayout.CENTER);
        add(panelBottom, BorderLayout.SOUTH);
        repaint();
        revalidate();
    }


    private boolean checkBeforeInsert() {
        String name = tfNameItem.getText().trim();
        String priceText = tfPriceItem.getText().trim();
        String odPriceText = tfOdPriceItem.getText().trim();
        int quantity = (int) tfQuantity.getValue();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên sản phẩm.");
            return false;
        }

        if (!Objects.equals(tfTypeItem.getSelectedItem(), "Đồ ăn") && quantity <= 0) {
            JOptionPane.showMessageDialog(this, "Số lượng phải lớn hơn 0.");
            return false;
        }

        if (odPriceText.isEmpty() || priceText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ giá và giá ban đầu.");
            return false;
        }

        try {
            int odPrice = Integer.parseInt(odPriceText);
            int price = Integer.parseInt(priceText);

            if (odPrice < 1000) {
                JOptionPane.showMessageDialog(this, "Giá ban đầu phải từ 1000 trở lên.");
                return false;
            }

            if (price < odPrice) {
                JOptionPane.showMessageDialog(this, "Giá hiện tại không được nhỏ hơn giá ban đầu.");
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Giá và giá ban đầu phải là số hợp lệ.");
            return false;
        }

        return true;
    }

    public boolean checkStaff() {
        String name = tfNameStaff.getText().trim();
        String phone = tfPhone.getText().trim();
        String sex = (String) tfSex.getSelectedItem();
        String position = (String) tfPosition.getSelectedItem();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Tên nhân viên không được để trống!");
            tfNameStaff.requestFocus();
            return false;
        }

        if (phone.length() < 10 || !phone.matches("\\d+")) {
            JOptionPane.showMessageDialog(null, "Số điện thoại phải có ít nhất 11 chữ số và chỉ chứa số!");
            tfPhone.requestFocus();
            return false;
        }

        return true;
    }


    private void addLabelAndComponent(JComponent label, JComponent input) {
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        input.setAlignmentX(Component.LEFT_ALIGNMENT);
        input.setMaximumSize(new Dimension(320, 30));
        panelCenter.add(label);
        panelCenter.add(input);
        panelCenter.add(Box.createVerticalStrut(5));
    }
//    Lam tiep phan check so luong, tru soluong, 4 btn moi
    private void setupmanager() {
        panelCenter.add(panelIMG);

        addLabelAndComponent(lbNameItem = new JLabel("Tên"), tfNameItem = new JTextField());
        addLabelAndComponent(lbTypeItem = new JLabel("Phân loại"), tfTypeItem = new JComboBox<>(listType));
        addLabelAndComponent(lbQuantityItem = new JLabel("Số lượng"), tfQuantity = new JSpinner(new SpinnerNumberModel(0, 0, 1000, 1)));
        addLabelAndComponent(lbOdPriceItem = new JLabel("Giá nhập"), tfOdPriceItem = new JTextField());
        addLabelAndComponent(lbPriceItem = new JLabel("Giá bán"), tfPriceItem = new JTextField());

        panelBottom.setLayout(new GridLayout(1, 3, 10, 10));
        btnDelete = new JButton("Xoá");
        btnEdit = new JButton("Sửa");
        btnSave = new JButton("Lưu");
        btnDelete.setForeground(Color.RED);
        panelBottom.add(btnDelete);
        panelBottom.add(btnEdit);
        panelBottom.add(btnSave);
    }

}
