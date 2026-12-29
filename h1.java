/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.widget.LinearLayout
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.widget.LinearLayout;
import com.Admin.corsewasky.AdminqActivity;

class h1
implements Runnable {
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
        if (this.b.isFinishing()) {
            return;
        }
        this.c.run();
        this.d.postDelayed((Runnable)this, 20000L);
    }
}

