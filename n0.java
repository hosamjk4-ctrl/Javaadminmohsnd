/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnClickListener
 *  android.net.Uri
 *  android.webkit.ValueCallback
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.DialogInterface;
import android.net.Uri;
import android.webkit.ValueCallback;
import com.Admin.corsewasky.m0;
import com.Admin.corsewasky.o0;

class n0
implements DialogInterface.OnClickListener {
    final /* synthetic */ o0 a;
    private final /* synthetic */ String b;
    private final /* synthetic */ Activity c;
    private final /* synthetic */ Runnable[] d;

    n0(o0 o02, String string, Activity activity, Runnable[] arrrunnable) {
        this.a = o02;
        this.b = string;
        this.c = activity;
        this.d = arrrunnable;
    }

    public void onClick(DialogInterface dialogInterface, int n2) {
        o0 o02 = this.a;
        StringBuilder stringBuilder = new StringBuilder(g.a("NDcyRFc7aSJIVDAgI3JIMDoiRFYycjZFVzsxNRA="));
        stringBuilder.append(Uri.encode((String)this.b));
        o02.c(stringBuilder.toString(), new m0(this, this.c, this.d));
    }
}

