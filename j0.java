package com.Admin.corsewasky;

import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import defpackage.g;

class j0 implements OnClickListener {
    final /* synthetic */ k0 a;
    private final /* synthetic */ String b;

    j0(k0 k0Var, String str) {
        this.a = k0Var;
        this.b = str;
    }

    public void onClick(DialogInterface dialogInterface, int i) {
        this.a.a.b(this.b, "all");
    }
}
