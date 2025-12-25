package Hibernate;

import jakarta.persistence.*;

@Entity
@Table(name = "tablescf")
public class Tables {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_TABLE")
    private int id_table;

    @Column(name = "STATUS")
    private int status;

    public int getId_table() {
        return id_table;
    }

    public void setId_table(int id_table) {
        this.id_table = id_table;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Tables(int id_table, int status) {
        this.id_table = id_table;
        this.status = status;
    }

    public Tables() {
    }
}
