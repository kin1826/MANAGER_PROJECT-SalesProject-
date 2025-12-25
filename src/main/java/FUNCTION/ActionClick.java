package FUNCTION;

import Hibernate.Bill;
import Hibernate.Item;
import Hibernate.Staff;
import Hibernate.Tables;

public interface ActionClick {
    void getItemClick(Item item);
    void getStaffClick(Staff staff);
    void changeTypeShow(String type);
    void sendJoinTableToServer(String table);
    void setTableNowToBillDetails(Tables table, Bill bill);
    void insert(Tables table, Bill bill);
    void updateShow();
    void loadShow(String type);
    void choiceTable(Tables table);
    void changeBill();
}
