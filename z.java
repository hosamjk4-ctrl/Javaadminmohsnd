/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.Admin.corsewasky;

import android.app.Activity;
import com.Admin.corsewasky.a0;

class z
implements Runnable {
    final /* synthetic */ a0 a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ String c;
    private final /* synthetic */ String d;

    z(a0 a02, Activity activity, String string, String string2) {
        this.a = a02;
        this.b = activity;
        this.c = string;
        this.d = string2;
    }

    public void run() {
        if (!this.b.isFinishing()) {
            a0.a(this.a).b(this.c, this.d);
        }
    }
}

