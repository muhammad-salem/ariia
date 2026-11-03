module ariia.network.monitor {
    requires static lombok;
    requires network.speed;
    requires network.connectivity;
    requires lawnha;
    requires ariia.utils;
    requires ariia.models;
    exports org.ariia.monitors;
    opens org.ariia.monitors to com.google.gson;
}