package FUNCTION;

import Hibernate.*;
import org.hibernate.Session;

import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class DetailRightControl {
    public static byte[] openFileChoiceImage() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        int result = fileChooser.showOpenDialog(null);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                return Files.readAllBytes(file.toPath());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static void insertNewItem(String name, String type, int quantity, int od_price, int price, byte[] image) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            Item item = new Item();
            item.setName(name);
            item.setType(type);
            item.setQuantity(quantity);
            item.setOd_price(od_price);
            item.setPrice(price);
            item.setImage(image);

            session.persist(item);
            session.getTransaction().commit();

            JOptionPane.showMessageDialog(null, "Thêm sản phẩm thành công");
        } catch (Exception e) {
            session.getTransaction().rollback();
        } finally {
            session.close();
        }
    }

    public static void updateItem(int id, String name, String type, int quantity, int od_price, int price, byte[] image) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            Item item = session.get(Item.class, id);

            if (item != null) {
                item.setName(name);
                item.setQuantity(quantity);
                item.setOd_price(od_price);
                item.setType(type);
                item.setPrice(price);
                item.setImage(image);

                session.merge(item);
            }

            session.getTransaction().commit();

            JOptionPane.showMessageDialog(null, "Sửa sản phẩm thành công");
        } catch (Exception e) {
            session.getTransaction().rollback();
        } finally {
            session.close();
        }
    }

    public static void deleteItem(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            Item item = session.get(Item.class, id);
            if (item != null) {
                session.remove(item);
            }

            session.getTransaction().commit();

            JOptionPane.showMessageDialog(null, "Xóa sản phẩm thành công");
        } catch (Exception e) {
            session.getTransaction().rollback();
        } finally {
            session.close();
        }
    }

    public static List<Detail> getDetailOfBill(Bill bill) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Detail> details = new ArrayList<>();

        try {
            session.beginTransaction();

            String hql = "FROM Detail d WHERE d.bill = :bill";
            details = session.createQuery(hql, Detail.class)
                    .setParameter("bill", bill).list();
            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return details;
    }

    public static void deleteDetail(Detail detail) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            session.remove(detail);
            session.getTransaction().commit();
            JOptionPane.showMessageDialog(null, "Xóa món thành công");
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static void updateQuantityDetail(Detail detail, int quantity) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            if (detail != null) {
                detail.setQuantity(quantity);
            }

            session.merge(detail);
            session.getTransaction().commit();
            JOptionPane.showMessageDialog(null, "Cập nhật thành công");
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static void cancelBill(Bill bill, List<Detail> details) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            for (Detail detail : details) {
                session.remove(detail);
            }

            session.remove(bill);
            session.getTransaction().commit();
            JOptionPane.showMessageDialog(null, "Hủy hóa đơn thành công");
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static void doneBill(Bill bill, List<Detail> details, int sum) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            for (Detail detail : details) {
                session.remove(detail);
            }

            bill.setStatus(1);
            bill.setSum(sum);

            session.merge(bill);
            session.getTransaction().commit();
            JOptionPane.showMessageDialog(null, "Thanh toán thành công");
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static String convertSexToEnglish(String sex) {
        return switch (sex) {
            case "Nam" -> "Male";
            case "Nữ" -> "Female";
            default -> "Other";
        };
    }
    public static String convertSexToVietnamese(String sex) {
        return switch (sex) {
            case "Male" -> "Nam";
            case "Female" -> "Nữ";
            default -> "Khác";
        };
    }
    public static String convertPositionToEnglish(String position) {
        return switch (position) {
            case "Quản lý" -> "Manager";
            case "Thu ngân" -> "Cashier";
            case "Order" -> "Waiter";
            case "Boy" -> "Runner";
            case "Bếp trưởng" -> "Head Chef";
            case "Bếp chính" -> "Main Chef";
            case "Phụ bếp" -> "Assistant Chef";
            case "Lễ Tân" -> "Receptionist";
            default -> "Unknown";
        };
    }
    public static String convertPositionToVietnamese(String position) {
        return switch (position) {
            case "Manager" -> "Quản lý";
            case "Cashier" -> "Thu ngân";
            case "Waiter" -> "Order";
            case "Runner" -> "Boy";
            case "Head Chef" -> "Bếp trưởng";
            case "Main Chef" -> "Bếp chính";
            case "Assistant Chef" -> "Phụ bếp";
            case "Receptionist" -> "Lễ Tân";
            default -> "Không rõ";
        };
    }

    public static void addNewStaff(String name, String phone, String sex, String position, String name_login) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            Staff staff = new Staff();
            staff.setName(name);
            staff.setPhone(phone);
            staff.setSex(sex);
            staff.setPosition(position);
            staff.setName_login(name_login);

            session.persist(staff);
            session.getTransaction().commit();
            JOptionPane.showMessageDialog(null, "Thêm nhân viên thành công");
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static void updateStaff(Staff staff, String name, String phone, String sex, String position, String name_login) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            if (staff != null) {
                staff.setName(name);
                staff.setPhone(phone);
                staff.setSex(sex);
                staff.setPosition(position);
                staff.setName_login(name_login);

                session.merge(staff);

                session.getTransaction().commit();
                JOptionPane.showMessageDialog(null, "Sửa nhân viên thành công");
            }
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static void deleteStaff(Staff staff) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            if (staff != null) {
                session.remove(staff);

                session.getTransaction().commit();
                JOptionPane.showMessageDialog(null, "Xóa nhân viên thành công");
            }
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
