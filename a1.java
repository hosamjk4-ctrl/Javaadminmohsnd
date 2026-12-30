package com.Admin.corsewasky;

import android.view.View;
import android.view.View.OnClickListener;
import defpackage.g;

class a1 implements OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ String[] b;
    private final /* synthetic */ Runnable c;

    a1(AdminqActivity adminqActivity, String[] strArr, Runnable runnable) {
        this.a = adminqActivity;
        this.b = strArr;
        this.c = runnable;
    }

    public void onClick(View view) {
        this.b[0] = "0";
        this.c.run();
    }
}
