package com.Admin.corsewasky;

import android.app.Activity;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Toast;
import defpackage.g;

class o implements OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ Runnable[] b;
    private final /* synthetic */ Activity c;

    o(AdminqActivity adminqActivity, Runnable[] runnableArr, Activity activity) {
        this.a = adminqActivity;
        this.b = runnableArr;
        this.c = activity;
    }

    public void onClick(View view) {
        this.b[0].run();
        Toast.makeText(this.c, "جاري التحديث...", 0).show();
    }
}
