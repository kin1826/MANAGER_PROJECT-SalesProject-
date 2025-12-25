package FUNCTION;

import GUI.MANAGER.ShowItem;
import Hibernate.*;
import com.sun.jna.platform.win32.Winspool;
import org.hibernate.Session;
import org.hibernate.query.Query;

import javax.swing.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ShowItemControl {
    public static void createNewTable() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            Tables table = new Tables();
            session.persist(table);
            session.getTransaction().commit();

            JOptionPane.showMessageDialog(null, "Tạo bàn mới thành công");
        } catch (Exception e) {
            session.getTransaction().rollback();
        } finally {
            session.close();
        }
    }

    public static List<Tables> getAllTable() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Tables> tables = new ArrayList<>();

        try {
            session.beginTransaction();

            tables = session.createQuery("FROM Tables", Tables.class).list();

            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
        } finally {
            session.close();
        }
        return tables;
    }

    public static List<Item> getItem(String typeItem) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Item> items = new ArrayList<>();

        String hql;
        if (typeItem == null || typeItem.equalsIgnoreCase("all")) {
            hql = "FROM Item";
        } else if (typeItem.equalsIgnoreCase("food")) {
            hql = "FROM Item WHERE type = 'food'";
        } else if (typeItem.equalsIgnoreCase("drink")) {
            hql = "FROM Item WHERE type = 'drink'";
        } else if (typeItem.equalsIgnoreCase("other")) {
            hql = "FROM Item WHERE type = 'other'";
        } else {
            hql = "FROM Item";
        }

        try {
            session.beginTransaction();

            items = session.createQuery(hql, Item.class).list();

            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
        } finally {
            session.close();
        }
        return items;
    }

    public static void deleteTable(Tables table) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            session.remove(table);

            session.getTransaction().commit();

            JOptionPane.showMessageDialog(null, "Đã xoá bàn " + table.getId_table());
        } catch (Exception e) {
            session.getTransaction().rollback();
        } finally {
            session.close();
        }
    }

    public static void createnewCus(String numberPhone) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            Customer customer = new Customer();
            customer.setPhone(numberPhone);
            customer.setSum(0);

            session.persist(customer);
            session.getTransaction().commit();

            JOptionPane.showMessageDialog(null, "Thêm khách hàng thành công");
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static boolean checkHaveCus(String numberPhone) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            Customer customer = session.get(Customer.class, numberPhone);
            session.getTransaction().commit();
            return customer != null;
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }

    public static void createNewBill(Tables table, int staff_ID, String ID_Cus) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            //0 dang dung
            //1 da thanh toan
            Bill bill = new Bill();
            bill.setId_staff(staff_ID);
            bill.setId_cus(ID_Cus);
            bill.setId_table(table.getId_table());
            bill.setDate(LocalDateTime.now());
            bill.setStatus(0);

            session.persist(bill);
            session.getTransaction().commit();

            JOptionPane.showMessageDialog(null, "Tạo bill thành công");
        } catch (Exception e) {
            session.getTransaction().rollback();
        } finally {
            session.close();
        }
    }

    public static void changeStatusTable(Tables table, int status) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            //0 la chua dung
            //1 la dang dung
            //2 la dang order
            table.setStatus(status);

            session.merge(table);
            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
        } finally {
            session.close();
        }
    }

    public static Bill getBillByTable(Tables table) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Bill bill = null;

        try {
            session.beginTransaction();

            if (table.getStatus() == 1) {
                String hql = "FROM Bill WHERE id_table = :tableId AND status = 0";
                bill = session.createQuery(hql, Bill.class)
                        .setParameter("tableId", table.getId_table())
                        .uniqueResult();
            }

            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
        } finally {
            session.close();
        }

        return bill;
    }

    public static void insertToDetail(Bill bill, Item item, int quantity, String note) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            Detail detail = new Detail();
            detail.setIdBill(bill);
            detail.setIdItem(item);
            detail.setQuantity(quantity);
            detail.setTime(LocalDateTime.now());
            detail.setNote(note);

            session.persist(detail);
            session.getTransaction().commit();
            JOptionPane.showMessageDialog(null, "Thêm món thành công");
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static void reduceQuantity(Item item, int quantityInput) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            if (item != null) {
                item.setQuantity(item.getQuantity() - quantityInput);
            }
            session.merge(item);
            session.getTransaction().commit();
            System.out.println("thay doi thanh cong");
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static List<Staff> getAllStaff() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Staff> staffs = new ArrayList<>();

        try {
            session.beginTransaction();

            staffs = session.createQuery("FROM Staff WHERE name_login NOT IN ('admin', 'system', 'root')", Staff.class).list();

            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return staffs;
    }

    public static int[] getSumOfBillByDay(LocalDate today) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        int count = 0;
        int total = 0;

        try {
            session.beginTransaction();

            // Lấy count và sum theo ngày (giả sử today có dạng "2025-06-02")
            String hql = "SELECT COUNT(b.id), COALESCE(SUM(b.sum), 0) FROM Bill b WHERE DATE(b.date) = :today";
            Object[] result = (Object[]) session.createQuery(hql)
                    .setParameter("today", today)
                    .uniqueResult();

            if (result != null) {
                count = ((Long) result[0]).intValue();
                total = ((Long) result[1]).intValue();
            }

            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }

        return new int[]{count, total};
    }

    public static int[] getSumOfBillByMonth(String yearMonth) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        int count = 0;
        int total = 0;

        try {
            session.beginTransaction();

            String hql = "SELECT COUNT(b), SUM(b.sum) FROM Bill b WHERE FUNCTION('DATE_FORMAT', b.date, '%Y-%m') = :month";
            Object[] result = (Object[]) session.createQuery(hql)
                    .setParameter("month", yearMonth)
                    .uniqueResult();

            if (result != null) {
                count = ((Long) result[0]).intValue();
                total = result[1] != null ? ((Number) result[1]).intValue() : 0;
            }

            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }

        return new int[]{count, total};
    }

    public static List<Bill> getBillDone() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Bill> bills = new ArrayList<>();

        try {
            session.beginTransaction();

            bills = session.createQuery("FROM Bill WHERE status = 1", Bill.class).list();

            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return bills;
    }

    public static List<Item> getItemFind(String name) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Item> items = new ArrayList<>();

        try {
            session.beginTransaction();

            String hql = "FROM Item WHERE name LIKE :name";
            Query<Item> query = session.createQuery(hql, Item.class);
            query.setParameter("name", "%" + name + "%");
            items = query.list();

            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return items;
    }
}
