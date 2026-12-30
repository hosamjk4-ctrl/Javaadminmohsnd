package com.Admin.corsewasky;

import android.app.Activity;
import android.widget.LinearLayout;

class g1 implements Runnable {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ String b;
    private final /* synthetic */ Activity c;
    private final /* synthetic */ LinearLayout d;
    private final /* synthetic */ f0 e;

    g1(AdminqActivity adminqActivity, String str, Activity activity, LinearLayout linearLayout, f0 f0Var) {
        this.a = adminqActivity;
        this.b = str;
        this.c = activity;
        this.d = linearLayout;
        this.e = f0Var;
    }

    public void run() {
        new Thread(new f1(this, this.b, this.c, this.d, this.e)).start();
    }
}
