module com.svja.itc.aeromanager {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;
    requires jakarta.persistence;
    requires jakarta.validation;
    requires static lombok;

    opens com.svja.itc.aeromanager to javafx.fxml;
    exports com.svja.itc.aeromanager;
}