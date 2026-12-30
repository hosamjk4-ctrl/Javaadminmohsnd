package com.Admin.corsewasky;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import android.net.Uri;
import defpackage.g;

class n0 implements OnClickListener {
    final /* synthetic */ o0 a;
    private final /* synthetic */ String b;
    private final /* synthetic */ Activity c;
    private final /* synthetic */ Runnable[] d;

    n0(o0 o0Var, String str, Activity activity, Runnable[] runnableArr) {
        this.a = o0Var;
        this.b = str;
        this.c = activity;
        this.d = runnableArr;
    }

    public void onClick(DialogInterface dialogInterface, int i) {
        o0 o0Var = this.a;
        StringBuilder stringBuilder = new StringBuilder("action=delete_pending&phones=");
        stringBuilder.append(Uri.encode(this.b));
        o0Var.c(stringBuilder.toString(), new m0(this, this.c, this.d));
    }
}
