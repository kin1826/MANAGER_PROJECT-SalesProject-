package Hibernate;

import jakarta.persistence.*;

@Entity
@Table(name = "customer")
public class Customer {
    @Id
    @Column(name = "PHONE", length = 30)
    private String phone;

    @Column(name = "SUM")
    private int sum;

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getSum() {
        return sum;
    }

    public void setSum(int sum) {
        this.sum = sum;
    }

    public Customer(String phone, int sum) {
        this.phone = phone;
        this.sum = sum;
    }

    public Customer() {
    }
}
