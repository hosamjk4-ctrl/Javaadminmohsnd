/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnClickListener
 *  java.lang.Object
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.DialogInterface;
import com.Admin.corsewasky.l1;

class k1
implements DialogInterface.OnClickListener {
    final /* synthetic */ l1 a;
    private final /* synthetic */ Activity b;

    k1(l1 l12, Activity activity) {
        this.a = l12;
        this.b = activity;
    }

    public void onClick(DialogInterface dialogInterface, int n2) {
        this.b.finishAffinity();
    }
}

