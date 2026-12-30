package com.Admin.corsewasky;

import android.view.View;
import android.view.View.OnClickListener;

class n1 implements OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ Runnable b;

    n1(AdminqActivity adminqActivity, Runnable runnable) {
        this.a = adminqActivity;
        this.b = runnable;
    }

    public void onClick(View view) {
        this.b.run();
    }
}
