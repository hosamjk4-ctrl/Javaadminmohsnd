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
import com.Admin.corsewasky.y0;

class x0
implements Runnable {
    final /* synthetic */ y0 a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ String c;

    x0(y0 y02, Activity activity, String string) {
        this.a = y02;
        this.b = activity;
        this.c = string;
    }

    public void run() {
        Toast.makeText((Context)this.b, (CharSequence)this.c, (int)1).show();
    }
}

