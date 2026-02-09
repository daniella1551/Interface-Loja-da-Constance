module com.example.criacaointerfaceconstance {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.criacaointerfaceconstance to javafx.fxml;
    exports com.example.criacaointerfaceconstance;
    exports com.example.criacaointerfaceconstance.controller;
    opens com.example.criacaointerfaceconstance.controller to javafx.fxml;
}