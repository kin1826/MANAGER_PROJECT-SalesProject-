package Hibernate;

import jakarta.persistence.*;

@Entity
@Table(name = "item")
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_ITEM")
    private int id_item;

    @Column(name = "NAME")
    private String name;

    @Column(name = "TYPE")
    private String type;

    @Column(name = "QUANTITY")
    private int quantity;

    @Column(name = "OD_PRICE")
    private int od_price;

    @Column(name = "PRICE")
    private int price;

    @Lob
    @Column(name = "IMAGE")
    private byte[] image;

    // Getters and Setters
    public int getId_item() {
        return id_item;
    }

    public void setId_item(int id_item) {
        this.id_item = id_item;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getOd_price() {
        return od_price;
    }

    public void setOd_price(int od_price) {
        this.od_price = od_price;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public Item(int id_item, String name, String type, int quantity, int od_price, int price, byte[] image) {
        this.id_item = id_item;
        this.name = name;
        this.type = type;
        this.quantity = quantity;
        this.od_price = od_price;
        this.price = price;
        this.image = image;
    }

    public Item() {
    }
}
