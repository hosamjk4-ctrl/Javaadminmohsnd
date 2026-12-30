package com.Admin.corsewasky;

import android.app.Activity;

class z0 implements Runnable {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ String[] b;
    private final /* synthetic */ String c;
    private final /* synthetic */ Activity d;

    z0(AdminqActivity adminqActivity, String[] strArr, String str, Activity activity) {
        this.a = adminqActivity;
        this.b = strArr;
        this.c = str;
        this.d = activity;
    }

    public void run() {
        new Thread(new y0(this, this.c, this.b[0], this.d)).start();
    }
}
