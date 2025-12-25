package Hibernate;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "detail")
public class Detail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private int id;

    @ManyToOne
    @JoinColumn(name = "ID_BILL")
    private Bill bill;

    @ManyToOne
    @JoinColumn(name = "ID_ITEM")
    private Item item;

    @Column(name = "QUANTITY")
    private int quantity;

    @Column(name = "TIME")
    private LocalDateTime time;

    @Column(name = "NOTE", columnDefinition = "TINYTEXT")
    private String note;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Bill getIdBill() {
        return bill;
    }

    public void setIdBill(Bill bill) {
        this.bill = bill;
    }

    public Item getIdItem() {
        return item;
    }

    public void setIdItem(Item idItem) {
        this.item = idItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public Detail() {}

    public Detail(Bill idBill, Item idItem, int quantity, LocalDateTime time, String note) {
        this.bill = idBill;
        this.item = idItem;
        this.quantity = quantity;
        this.time = time;
        this.note = note;
    }
}
