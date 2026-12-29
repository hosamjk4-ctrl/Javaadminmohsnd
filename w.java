/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.webkit.ValueCallback
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.webkit.ValueCallback;
import com.Admin.corsewasky.AdminqActivity;
import com.Admin.corsewasky.v;

class w
implements ValueCallback {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ String b;
    private final /* synthetic */ Activity c;
    private final /* synthetic */ Runnable d;

    w(AdminqActivity adminqActivity, String string, Activity activity, Runnable runnable) {
        this.a = adminqActivity;
        this.b = string;
        this.c = activity;
        this.d = runnable;
    }

    public void a(String string) {
        new Thread((Runnable)new v(this, string, this.b, this.c, this.d)).start();
    }
}

