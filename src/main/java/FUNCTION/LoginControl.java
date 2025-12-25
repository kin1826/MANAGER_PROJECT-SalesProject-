package FUNCTION;

import Hibernate.HibernateUtil;
import Hibernate.Staff;
import LIB.PasswordLib;
import org.hibernate.Session;

import javax.swing.*;

public class LoginControl {
    public static boolean checkLogin(String username, String password) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            String hql = "FROM Staff WHERE name_login = :username";
            Staff staff = session.createQuery(hql, Staff.class)
                    .setParameter("username", username)
                    .uniqueResult();

            session.getTransaction().commit();

            if (staff != null && PasswordLib.check(password, staff.getPass()) && staff.getStatus_login() == 0) {
                changeStatusStaff(staff, 1);
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        } finally {
            session.close();
        }

        return false;
    }

    public static void changeStatusStaff(Staff staff, int status) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            if (staff != null) {
                staff.setStatus_login(status);

                session.merge(staff);

                session.getTransaction().commit();
            }
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        } finally {
            session.close();
        }
    }

    public static Staff getStaff(String username) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            String hql = "FROM Staff WHERE name_login = :username";

            Staff staff = (Staff) session.createQuery(hql)
                    .setParameter("username", username)
                    .uniqueResult();
            session.getTransaction().commit();
            return staff;
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        } finally {
            session.close();
        }
        return null;
    }

    public static void changePass(Staff staff, String newPass) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            if (staff != null) {
                staff.setPass(PasswordLib.hashWithBCrypt(newPass));

                session.merge(staff);

                session.getTransaction().commit();
                JOptionPane.showMessageDialog(null, "Đổi mật khẩu thành công");
            }
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        } finally {
            session.close();
        }
    }

    public static void createStaffHaveNameLogin(String username, String password) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();

            Staff staff = getStaff(username);
            if (staff != null) {
                staff.setPass(PasswordLib.hashWithBCrypt(password));

                session.merge(staff);
                session.getTransaction().commit();
                JOptionPane.showMessageDialog(null, "Tạo tài khoản thành công");
            } else JOptionPane.showMessageDialog(null, "Tài khoản không tồn tại");
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        } finally {
            session.close();
        }
    }
}
