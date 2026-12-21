package com.vantersea.contracts;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/** Marks an HTTP-style entry point. */
@Retention(RetentionPolicy.RUNTIME)
public @interface Route {
    String method();
    String path();
}
