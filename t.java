/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.SharedPreferences
 *  android.widget.TextView
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.util.ArrayList
 *  java.util.HashMap
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.SharedPreferences;
import android.widget.TextView;
import com.Admin.corsewasky.AdminqActivity;
import com.Admin.corsewasky.s;
import java.util.ArrayList;
import java.util.HashMap;

class t
implements Runnable {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ String b;
    private final /* synthetic */ Activity c;
    private final /* synthetic */ TextView d;
    private final /* synthetic */ ArrayList e;
    private final /* synthetic */ HashMap f;
    private final /* synthetic */ HashMap g;
    private final /* synthetic */ HashMap h;
    private final /* synthetic */ HashMap i;
    private final /* synthetic */ HashMap j;
    private final /* synthetic */ HashMap k;
    private final /* synthetic */ HashMap l;
    private final /* synthetic */ HashMap m;
    private final /* synthetic */ HashMap n;
    private final /* synthetic */ HashMap o;
    private final /* synthetic */ SharedPreferences p;
    private final /* synthetic */ TextView q;
    private final /* synthetic */ TextView r;
    private final /* synthetic */ TextView s;
    private final /* synthetic */ TextView t;
    private final /* synthetic */ TextView u;
    private final /* synthetic */ TextView v;
    private final /* synthetic */ Runnable w;
    private final /* synthetic */ Runnable x;

    t(AdminqActivity adminqActivity, String string, Activity activity, TextView textView, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, HashMap hashMap3, HashMap hashMap4, HashMap hashMap5, HashMap hashMap6, HashMap hashMap7, HashMap hashMap8, HashMap hashMap9, HashMap hashMap10, SharedPreferences sharedPreferences, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, Runnable runnable, Runnable runnable2) {
        this.a = adminqActivity;
        this.b = string;
        this.c = activity;
        this.d = textView;
        this.e = arrayList;
        this.f = hashMap;
        this.g = hashMap2;
        this.h = hashMap3;
        this.i = hashMap4;
        this.j = hashMap5;
        this.k = hashMap6;
        this.l = hashMap7;
        this.m = hashMap8;
        this.n = hashMap9;
        this.o = hashMap10;
        this.p = sharedPreferences;
        this.q = textView2;
        this.r = textView3;
        this.s = textView4;
        this.t = textView5;
        this.u = textView6;
        this.v = textView7;
        this.w = runnable;
        this.x = runnable2;
    }

    public void run() {
        s s2 = new s(this, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x);
        Thread thread = new Thread((Runnable)s2);
        thread.start();
    }
}

