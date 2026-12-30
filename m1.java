package com.Admin.corsewasky;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;

class m1 implements Runnable {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ Dialog b;
    private final /* synthetic */ Activity c;

    m1(AdminqActivity adminqActivity, Dialog dialog, Activity activity) {
        this.a = adminqActivity;
        this.b = dialog;
        this.c = activity;
    }

    public void run() {
        this.b.show();
        if (this.b.getWindow() != null) {
            this.b.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            this.b.getWindow().setLayout((int) (((float) this.c.getResources().getDisplayMetrics().widthPixels) * 0.96f), -2);
        }
    }
}
