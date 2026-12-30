package com.Admin.corsewasky;

import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;

class i0 implements OnClickListener {
    final /* synthetic */ k0 a;
    private final /* synthetic */ String b;
    private final /* synthetic */ String[] c;

    i0(k0 k0Var, String str, String[] strArr) {
        this.a = k0Var;
        this.b = str;
        this.c = strArr;
    }

    public void onClick(DialogInterface dialogInterface, int i) {
        this.a.a.b(this.b, this.c[i]);
    }
}
