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

class j0
implements DialogInterface.OnClickListener {
    final /* synthetic */ k0 a;
    private final /* synthetic */ String b;

    j0(k0 k02, String string) {
        this.a = k02;
        this.b = string;
    }

    public void onClick(DialogInterface dialogInterface, int n2) {
        k0.a(this.a).b(this.b, g.a("NDgq"));
    }
}

