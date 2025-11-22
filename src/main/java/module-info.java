module com.demo.helloworldjavafxwofxml {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.demo.helloworldjavafxwofxml to javafx.fxml;
    exports com.demo.helloworldjavafxwofxml;
}