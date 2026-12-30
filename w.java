package com.Admin.corsewasky;

import android.app.Activity;
import android.webkit.ValueCallback;

class w implements ValueCallback {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ String b;
    private final /* synthetic */ Activity c;
    private final /* synthetic */ Runnable d;

    w(AdminqActivity adminqActivity, String str, Activity activity, Runnable runnable) {
        this.a = adminqActivity;
        this.b = str;
        this.c = activity;
        this.d = runnable;
    }

    /* renamed from: a */
    public void onReceiveValue(String str) {
        new Thread(new v(this, str, this.b, this.c, this.d)).start();
    }
}
