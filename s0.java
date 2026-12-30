package com.Admin.corsewasky;

import android.app.Activity;
import android.app.AlertDialog.Builder;
import android.view.View;
import android.view.View.OnClickListener;
import defpackage.g;

class s0 implements OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ o0 c;
    private final /* synthetic */ Runnable d;

    s0(AdminqActivity adminqActivity, Activity activity, o0 o0Var, Runnable runnable) {
        this.a = adminqActivity;
        this.b = activity;
        this.c = o0Var;
        this.d = runnable;
    }

    public void onClick(View view) {
        new Builder(this.b).setMessage("مسح كل الأنشطة؟ هتلاقيها في المحذوفات.").setPositiveButton("مسح", new r0(this, this.c, this.d)).setNegativeButton("إلغاء", null).show();
    }
}
