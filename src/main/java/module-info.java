module ch.makery.address {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.prefs;
    requires jakarta.xml.bind;


    opens ch.makery.address.view to javafx.fxml;

    opens ch.makery.address.model to javafx.base, jakarta.xml.bind, org.glassfish.jaxb.core, org.glassfish.jaxb.runtime;
    opens ch.makery.address.util to jakarta.xml.bind, org.glassfish.jaxb.core, org.glassfish.jaxb.runtime;
    exports ch.makery.address;
}