package com.Admin.corsewasky;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;

class k1 implements OnClickListener {
    final /* synthetic */ l1 a;
    private final /* synthetic */ Activity b;

    k1(l1 l1Var, Activity activity) {
        this.a = l1Var;
        this.b = activity;
    }

    public void onClick(DialogInterface dialogInterface, int i) {
        this.b.finishAffinity();
    }
}
