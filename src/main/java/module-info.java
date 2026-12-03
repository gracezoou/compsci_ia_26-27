module ia_demo.scheduler {
    requires javafx.controls;
    requires transitive javafx.graphics;
    requires java.sql;
    requires com.google.api.services.sheets;
    requires google.api.client;
    requires com.google.api.client;
    requires com.google.api.client.json.gson;
    exports scheduler;
    exports scheduler.model;
    exports scheduler.pages;
}
