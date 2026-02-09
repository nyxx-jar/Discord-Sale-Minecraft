/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
import org.slf4j.spi.SLF4JServiceProvider;

module org.slf4j {
    exports org.slf4j;
    exports org.slf4j.spi;
    exports org.slf4j.event;
    exports org.slf4j.helpers;

    uses SLF4JServiceProvider;

}

