/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.content.Context
 *  java.lang.Thread
 *  java.lang.Thread$UncaughtExceptionHandler
 */
package com.Admin.corsewasky;

import android.app.Application;
import android.content.Context;
import com.Admin.corsewasky.u1;

public class SketchApplication
extends Application {
    private static Context a;

    public static Context a() {
        return a;
    }

    public void onCreate() {
        a = this.getApplicationContext();
        Thread.setDefaultUncaughtExceptionHandler((Thread.UncaughtExceptionHandler)new u1(this));
        f.d();
        super.onCreate();
    }
}

