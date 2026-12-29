/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 */
package com.Admin.corsewasky;

import android.app.Activity;
import com.Admin.corsewasky.AdminqActivity;
import com.Admin.corsewasky.y0;

class z0
implements Runnable {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ String[] b;
    private final /* synthetic */ String c;
    private final /* synthetic */ Activity d;

    z0(AdminqActivity adminqActivity, String[] arrstring, String string, Activity activity) {
        this.a = adminqActivity;
        this.b = arrstring;
        this.c = string;
        this.d = activity;
    }

    public void run() {
        String string = this.b[0];
        new Thread((Runnable)new y0(this, this.c, string, this.d)).start();
    }
}

