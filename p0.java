/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.webkit.ValueCallback
 *  java.lang.Object
 */
package com.Admin.corsewasky;

import android.view.View;
import android.webkit.ValueCallback;
import com.Admin.corsewasky.AdminqActivity;

class p0
implements View.OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ ValueCallback b;

    p0(AdminqActivity adminqActivity, ValueCallback valueCallback) {
        this.a = adminqActivity;
        this.b = valueCallback;
    }

    public void onClick(View view) {
        this.b.onReceiveValue((Object)g.a("NDcyRFc7aTVZVyULM11cNCAj"));
    }
}

