package com.Admin.corsewasky;

import android.app.Activity;
import android.widget.LinearLayout;

class h1 implements Runnable {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ Runnable c;
    private final /* synthetic */ LinearLayout d;

    h1(AdminqActivity adminqActivity, Activity activity, Runnable runnable, LinearLayout linearLayout) {
        this.a = adminqActivity;
        this.b = activity;
        this.c = runnable;
        this.d = linearLayout;
    }

    public void run() {
        if (!this.b.isFinishing()) {
            this.c.run();
            this.d.postDelayed(this, 20000);
        }
    }
}
