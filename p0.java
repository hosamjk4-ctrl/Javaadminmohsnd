package com.Admin.corsewasky;

import android.view.View;
import android.view.View.OnClickListener;
import android.webkit.ValueCallback;
import defpackage.g;

class p0 implements OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ ValueCallback b;

    p0(AdminqActivity adminqActivity, ValueCallback valueCallback) {
        this.a = adminqActivity;
        this.b = valueCallback;
    }

    public void onClick(View view) {
        this.b.onReceiveValue("action=stop_update");
    }
}
