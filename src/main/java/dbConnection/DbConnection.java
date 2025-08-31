package dbConnection;

import Model.Customer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DbConnection {
    public static ObservableList<Customer> addCustomerList = FXCollections.observableArrayList();

    public static void add(Customer customer){
        addCustomerList.add(customer);
    }
}
