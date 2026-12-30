package com.Admin.corsewasky;

import android.app.Activity;

class z implements Runnable {
    final /* synthetic */ a0 a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ String c;
    private final /* synthetic */ String d;

    z(a0 a0Var, Activity activity, String str, String str2) {
        this.a = a0Var;
        this.b = activity;
        this.c = str;
        this.d = str2;
    }

    public void run() {
        if (!this.b.isFinishing()) {
            this.a.a.b(this.c, this.d);
        }
    }
}
