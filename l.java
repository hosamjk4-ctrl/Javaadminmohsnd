/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.util.HashMap
 */
package com.Admin.corsewasky;

import android.app.Activity;
import com.Admin.corsewasky.AdminqActivity;
import com.Admin.corsewasky.k;
import java.util.HashMap;

class l
implements Runnable {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ String[] b;
    private final /* synthetic */ String[] c;
    private final /* synthetic */ String[] d;
    private final /* synthetic */ long[] e;
    private final /* synthetic */ boolean[] f;
    private final /* synthetic */ String[] g;
    private final /* synthetic */ String[] h;
    private final /* synthetic */ HashMap i;
    private final /* synthetic */ HashMap j;
    private final /* synthetic */ String k;
    private final /* synthetic */ String l;
    private final /* synthetic */ Activity m;
    private final /* synthetic */ Runnable[] n;

    l(AdminqActivity adminqActivity, String[] arrstring, String[] arrstring2, String[] arrstring3, long[] arrl, boolean[] arrbl, String[] arrstring4, String[] arrstring5, HashMap hashMap, HashMap hashMap2, String string, String string2, Activity activity, Runnable[] arrrunnable) {
        this.a = adminqActivity;
        this.b = arrstring;
        this.c = arrstring2;
        this.d = arrstring3;
        this.e = arrl;
        this.f = arrbl;
        this.g = arrstring4;
        this.h = arrstring5;
        this.i = hashMap;
        this.j = hashMap2;
        this.k = string;
        this.l = string2;
        this.m = activity;
        this.n = arrrunnable;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void run() {
        String string;
        String string2 = this.b[0];
        String string3 = this.c[0];
        String string4 = this.d[0];
        long l2 = this.e[0];
        boolean bl = this.f[0];
        String string5 = this.g[0];
        String string6 = this.h[0];
        if (this.i.containsKey((Object)string2)) {
            string = (String)this.i.get((Object)string2);
        } else {
            StringBuilder stringBuilder = new StringBuilder(g.a("jNGenuD/jOj1l4zRZg=="));
            stringBuilder.append(string2);
            string = stringBuilder.toString();
        }
        String string7 = string;
        String string8 = this.j.containsKey((Object)string2) ? (String)this.j.get((Object)string2) : g.a("Fi0kSEp1ByNOTSc9MlQ=");
        String string9 = string8;
        Thread thread = new Thread((Runnable)new k(this, this.k, string2, string7, string9, string3, string4, l2, bl, this.l, string6, string5, this.m, this.n));
        thread.start();
    }
}

