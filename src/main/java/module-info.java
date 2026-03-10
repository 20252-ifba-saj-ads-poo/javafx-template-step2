module br.edu.ifba.saj.fwads {
    requires javafx.controls;
    requires javafx.fxml;    
    requires org.hibernate.orm.core;
    requires jakarta.persistence;
    requires jakarta.validation;
    requires org.jboss.logging;
    requires java.logging;


    opens br.edu.ifba.saj.fwads.controller to javafx.fxml, org.hibernate.orm.core, org.hibernate.validator;
    opens br.edu.ifba.saj.fwads.model to javafx.base, javafx.fxml, org.hibernate.orm.core, org.hibernate.validator, jakarta.validation, org.jboss.logging;
    
    exports br.edu.ifba.saj.fwads;
    exports br.edu.ifba.saj.fwads.model;

    
}
