package Hibernate;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bill")
public class Bill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_BIL") // đúng theo tên cột trong ảnh là ID_BIL, không phải ID_BILL
    private int id_bill;

    @Column(name = "ID_STAFF")
    private int id_staff;

    @Column(name = "ID_CUS")
    private String id_cus;

    @Column(name = "ID_TABLE")
    private int id_table;

    @Column(name = "DATE")
    private LocalDateTime date;

    @Column(name = "STATUS")
    private int status;

    @Column(name = "SUM")
    private int sum;

    public int getId_bill() {
        return id_bill;
    }

    public void setId_bill(int id_bill) {
        this.id_bill = id_bill;
    }

    public int getId_staff() {
        return id_staff;
    }

    public void setId_staff(int id_staff) {
        this.id_staff = id_staff;
    }

    public String getId_cus() {
        return id_cus;
    }

    public void setId_cus(String id_cus) {
        this.id_cus = id_cus;
    }

    public int getId_table() {
        return id_table;
    }

    public void setId_table(int id_table) {
        this.id_table = id_table;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getSum() {
        return sum;
    }

    public void setSum(int sum) {
        this.sum = sum;
    }

    public Bill() {}

    public Bill(int id_staff, String id_cus, int id_table, LocalDateTime date, int status, int sum) {
        this.id_staff = id_staff;
        this.id_cus = id_cus;
        this.id_table = id_table;
        this.date = date;
        this.status = status;
        this.sum = sum;
    }
}
