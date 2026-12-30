package com.Admin.corsewasky;

import android.app.Application;
import android.content.Context;
import defpackage.f;

public class SketchApplication extends Application {
    private static Context a;

    public static Context a() {
        return a;
    }

    public void onCreate() {
        a = getApplicationContext();
        Thread.setDefaultUncaughtExceptionHandler(new u1(this));
        f.d();
        super.onCreate();
    }
}
