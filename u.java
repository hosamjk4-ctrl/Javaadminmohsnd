/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.widget.Toast
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import com.Admin.corsewasky.v;

class u
implements Runnable {
    final /* synthetic */ v a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ String c;
    private final /* synthetic */ Runnable d;

    u(v v2, Activity activity, String string, Runnable runnable) {
        this.a = v2;
        this.b = activity;
        this.c = string;
        this.d = runnable;
    }

    public void run() {
        Toast.makeText((Context)this.b, (CharSequence)this.c, (int)0).show();
        this.d.run();
    }
}

