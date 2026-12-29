/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Process
 *  android.util.Log
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Thread$UncaughtExceptionHandler
 *  java.lang.Throwable
 */
package com.Admin.corsewasky;

import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.util.Log;
import com.Admin.corsewasky.DebugActivity;
import com.Admin.corsewasky.SketchApplication;

class u1
implements Thread.UncaughtExceptionHandler {
    final /* synthetic */ SketchApplication a;

    u1(SketchApplication sketchApplication) {
        this.a = sketchApplication;
    }

    public void uncaughtException(Thread thread, Throwable throwable) {
        Intent intent = new Intent(this.a.getApplicationContext(), DebugActivity.class);
        intent.setFlags(268468224);
        intent.putExtra(g.a("MCY0Qko="), Log.getStackTraceString((Throwable)throwable));
        this.a.startActivity(intent);
        f.c(Log.getStackTraceString((Throwable)throwable));
        Process.killProcess((int)Process.myPid());
        System.exit((int)1);
    }
}

