package com.Admin.corsewasky;

import android.app.Activity;
import android.widget.Toast;

class u implements Runnable {
    final /* synthetic */ v a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ String c;
    private final /* synthetic */ Runnable d;

    u(v vVar, Activity activity, String str, Runnable runnable) {
        this.a = vVar;
        this.b = activity;
        this.c = str;
        this.d = runnable;
    }

    public void run() {
        Toast.makeText(this.b, this.c, 0).show();
        this.d.run();
    }
}
