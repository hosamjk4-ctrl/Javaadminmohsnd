/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.widget.LinearLayout
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.widget.LinearLayout;
import com.Admin.corsewasky.AdminqActivity;
import com.Admin.corsewasky.f0;
import com.Admin.corsewasky.f1;

class g1
implements Runnable {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ String b;
    private final /* synthetic */ Activity c;
    private final /* synthetic */ LinearLayout d;
    private final /* synthetic */ f0 e;

    g1(AdminqActivity adminqActivity, String string, Activity activity, LinearLayout linearLayout, f0 f02) {
        this.a = adminqActivity;
        this.b = string;
        this.c = activity;
        this.d = linearLayout;
        this.e = f02;
    }

    public void run() {
        new Thread((Runnable)new f1(this, this.b, this.c, this.d, this.e)).start();
    }
}

