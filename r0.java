package com.Admin.corsewasky;

import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import defpackage.g;

class r0 implements OnClickListener {
    final /* synthetic */ s0 a;
    private final /* synthetic */ o0 b;
    private final /* synthetic */ Runnable c;

    r0(s0 s0Var, o0 o0Var, Runnable runnable) {
        this.a = s0Var;
        this.b = o0Var;
        this.c = runnable;
    }

    public void onClick(DialogInterface dialogInterface, int i) {
        this.b.c("action=clear_activity", new q0(this, this.c));
    }
}
