package controller;

import Model.Customer;
import dbConnection.DbConnection;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data

public class ViewCustomer {

    @FXML
    private TableColumn<?, ?> colAddress;

    @FXML
    private TableColumn<?, ?> colAge;

    @FXML
    private TableColumn<?, ?> colID;

    @FXML
    private TableColumn<?, ?> colName;

    @FXML
    private TableColumn<?, ?> colSalary;

    @FXML
    private TableView<Customer> tblCustomer;

    @FXML
    private TextField txtAddress;

    @FXML
    private TextField txtAge;

    @FXML
    private TextField txtId;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtSalary;


    public void tblLoard(){
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colAge.setCellValueFactory(new PropertyValueFactory<>("age"));
        colSalary.setCellValueFactory(new PropertyValueFactory<>("salary"));

        tblCustomer.setItems(DbConnection.addCustomerList);

    }
    @FXML
    void onActionAddCust(ActionEvent event) {

        DbConnection.add( new Customer(
                txtId.getText(),
                txtName.getText(),
                txtAddress.getText(),
                txtAge.getText(),
                Double.parseDouble(txtSalary.getText())));

                tblLoard();

    }

    @FXML
    void onActionLoardCust(ActionEvent event) {

        tblLoard();

    }

}
