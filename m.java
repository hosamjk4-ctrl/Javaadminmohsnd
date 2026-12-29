/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnClickListener
 *  android.widget.Toast
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.Toast;
import com.Admin.corsewasky.n;

class m
implements DialogInterface.OnClickListener {
    final /* synthetic */ n a;
    private final /* synthetic */ String[] b;
    private final /* synthetic */ String c;
    private final /* synthetic */ String[] d;
    private final /* synthetic */ boolean[] e;
    private final /* synthetic */ String[] f;
    private final /* synthetic */ long[] g;
    private final /* synthetic */ String[] h;
    private final /* synthetic */ String[] i;
    private final /* synthetic */ Runnable[] j;
    private final /* synthetic */ Activity k;

    m(n n2, String[] arrstring, String string, String[] arrstring2, boolean[] arrbl, String[] arrstring3, long[] arrl, String[] arrstring4, String[] arrstring5, Runnable[] arrrunnable, Activity activity) {
        this.a = n2;
        this.b = arrstring;
        this.c = string;
        this.d = arrstring2;
        this.e = arrbl;
        this.f = arrstring3;
        this.g = arrl;
        this.h = arrstring4;
        this.i = arrstring5;
        this.j = arrrunnable;
        this.k = activity;
    }

    public void onClick(DialogInterface dialogInterface, int n2) {
        long l2 = System.currentTimeMillis();
        this.b[0] = this.c;
        this.d[0] = g.a("NDcyRE4w");
        this.e[0] = false;
        if (n2 == 0) {
            this.f[0] = g.a("IjEjRlQs");
            this.g[0] = l2 + 604800000L;
        } else if (n2 == 1) {
            this.f[0] = g.a("ODsoWVA5LQ==");
            this.g[0] = l2 + 2592000000L;
        } else if (n2 == 2) {
            this.f[0] = g.a("LDEnX1Qs");
            this.g[0] = l2 + 31536000000L;
        } else {
            this.f[0] = g.a("OT0gSEw8OSM=");
            this.g[0] = 0L;
        }
        this.h[0] = g.a("jf6fqBiN/p+s4OyNzPS8dYzr9YuN856F");
        this.i[0] = g.a("Oj8=");
        this.j[0].run();
        Toast.makeText((Context)this.k, (CharSequence)g.a("jf6fqBiN85+p4P+Nx/WBjN6fqRi3yMM="), (int)0).show();
    }
}

