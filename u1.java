package com.Admin.corsewasky;

import android.content.Intent;
import android.os.Process;
import android.util.Log;
import defpackage.f;
import defpackage.g;
import java.lang.Thread.UncaughtExceptionHandler;

class u1 implements UncaughtExceptionHandler {
    final /* synthetic */ SketchApplication a;

    u1(SketchApplication sketchApplication) {
        this.a = sketchApplication;
    }

    public void uncaughtException(Thread thread, Throwable th) {
        Intent intent = new Intent(this.a.getApplicationContext(), DebugActivity.class);
        intent.setFlags(268468224);
        intent.putExtra("error", Log.getStackTraceString(th));
        this.a.startActivity(intent);
        f.c(Log.getStackTraceString(th));
        Process.killProcess(Process.myPid());
        System.exit(1);
    }
}
