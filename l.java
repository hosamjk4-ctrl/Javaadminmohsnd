package com.Admin.corsewasky;

import android.app.Activity;
import defpackage.g;
import java.util.HashMap;

class l implements Runnable {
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

    l(AdminqActivity adminqActivity, String[] strArr, String[] strArr2, String[] strArr3, long[] jArr, boolean[] zArr, String[] strArr4, String[] strArr5, HashMap hashMap, HashMap hashMap2, String str, String str2, Activity activity, Runnable[] runnableArr) {
        this.a = adminqActivity;
        this.b = strArr;
        this.c = strArr2;
        this.d = strArr3;
        this.e = jArr;
        this.f = zArr;
        this.g = strArr4;
        this.h = strArr5;
        this.i = hashMap;
        this.j = hashMap2;
        this.k = str;
        this.l = str2;
        this.m = activity;
        this.n = runnableArr;
    }

    public void run() {
        String str;
        Object obj = this.b[0];
        String str2 = this.c[0];
        String str3 = this.d[0];
        long j = this.e[0];
        boolean z = this.f[0];
        String str4 = this.g[0];
        String str5 = this.h[0];
        if (this.i.containsKey(obj)) {
            str = (String) this.i.get(obj);
        } else {
            StringBuilder stringBuilder = new StringBuilder("مستخدم ");
            stringBuilder.append(obj);
            str = stringBuilder.toString();
        }
        String str6 = str;
        if (this.j.containsKey(obj)) {
            str = (String) this.j.get(obj);
        } else {
            str = "Cyber Security";
        }
        new Thread(new k(this, this.k, obj, str6, str, str2, str3, j, z, this.l, str5, str4, this.m, this.n)).start();
    }
}
