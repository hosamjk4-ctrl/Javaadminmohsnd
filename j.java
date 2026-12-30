package com.Admin.corsewasky;

import android.app.Activity;
import android.widget.Toast;
import defpackage.g;

class j implements Runnable {
    final /* synthetic */ k a;
    private final /* synthetic */ Activity b;

    j(k kVar, Activity activity) {
        this.a = kVar;
        this.b = activity;
    }

    public void run() {
        Toast.makeText(this.b, "تعذر تحديث السيرفر", 0).show();
    }
}
