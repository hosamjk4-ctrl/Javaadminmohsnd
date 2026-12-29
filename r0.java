/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnClickListener
 *  android.webkit.ValueCallback
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.Admin.corsewasky;

import android.content.DialogInterface;
import android.webkit.ValueCallback;
import com.Admin.corsewasky.o0;
import com.Admin.corsewasky.q0;
import com.Admin.corsewasky.s0;

class r0
implements DialogInterface.OnClickListener {
    final /* synthetic */ s0 a;
    private final /* synthetic */ o0 b;
    private final /* synthetic */ Runnable c;

    r0(s0 s02, o0 o02, Runnable runnable) {
        this.a = s02;
        this.b = o02;
        this.c = runnable;
    }

    public void onClick(DialogInterface dialogInterface, int n2) {
        this.b.c(g.a("NDcyRFc7aSVBXTQmGUxbIT0wREws"), new q0(this, this.c));
    }
}

