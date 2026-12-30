package com.Admin.corsewasky;

import android.app.Activity;
import android.widget.Toast;

class x0 implements Runnable {
    final /* synthetic */ y0 a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ String c;

    x0(y0 y0Var, Activity activity, String str) {
        this.a = y0Var;
        this.b = activity;
        this.c = str;
    }

    public void run() {
        Toast.makeText(this.b, this.c, 1).show();
    }
}
