/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnClickListener
 *  java.lang.Object
 *  java.lang.String
 */
package com.Admin.corsewasky;

import android.content.DialogInterface;
import com.Admin.corsewasky.k0;

class i0
implements DialogInterface.OnClickListener {
    final /* synthetic */ k0 a;
    private final /* synthetic */ String b;
    private final /* synthetic */ String[] c;

    i0(k0 k02, String string, String[] arrstring) {
        this.a = k02;
        this.b = string;
        this.c = arrstring;
    }

    public void onClick(DialogInterface dialogInterface, int n2) {
        k0.a(this.a).b(this.b, this.c[n2]);
    }
}

