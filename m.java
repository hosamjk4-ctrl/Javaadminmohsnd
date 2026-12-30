package com.Admin.corsewasky;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import android.widget.Toast;
import defpackage.g;

class m implements OnClickListener {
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

    m(n nVar, String[] strArr, String str, String[] strArr2, boolean[] zArr, String[] strArr3, long[] jArr, String[] strArr4, String[] strArr5, Runnable[] runnableArr, Activity activity) {
        this.a = nVar;
        this.b = strArr;
        this.c = str;
        this.d = strArr2;
        this.e = zArr;
        this.f = strArr3;
        this.g = jArr;
        this.h = strArr4;
        this.i = strArr5;
        this.j = runnableArr;
        this.k = activity;
    }

    public void onClick(DialogInterface dialogInterface, int i) {
        long currentTimeMillis = System.currentTimeMillis();
        this.b[0] = this.c;
        this.d[0] = "active";
        this.e[0] = false;
        if (i == 0) {
            this.f[0] = "weekly";
            this.g[0] = currentTimeMillis + 604800000;
        } else if (i == 1) {
            this.f[0] = "monthly";
            this.g[0] = currentTimeMillis + 2592000000L;
        } else if (i == 2) {
            this.f[0] = "yearly";
            this.g[0] = currentTimeMillis + 31536000000L;
        } else {
            this.f[0] = "lifetime";
            this.g[0] = 0;
        }
        this.h[0] = "تم تفعيل حساب";
        this.i[0] = "ok";
        this.j[0].run();
        Toast.makeText(this.k, "تم التفعيل ✅", 0).show();
    }
}
