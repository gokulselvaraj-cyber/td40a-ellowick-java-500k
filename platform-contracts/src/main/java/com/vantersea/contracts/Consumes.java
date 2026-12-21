package com.vantersea.contracts;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/** Marks a message consumer for one topic. */
@Retention(RetentionPolicy.RUNTIME)
public @interface Consumes {
    String value();
}
