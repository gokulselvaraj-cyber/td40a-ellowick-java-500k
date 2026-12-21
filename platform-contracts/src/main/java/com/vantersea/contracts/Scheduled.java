package com.vantersea.contracts;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/** Marks a timer-driven entry point. */
@Retention(RetentionPolicy.RUNTIME)
public @interface Scheduled {
    String cron();
}
