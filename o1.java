package com.Admin.corsewasky;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;

class o1 implements OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ Button[] b;
    private final /* synthetic */ int c;
    private final /* synthetic */ Runnable d;

    o1(AdminqActivity adminqActivity, Button[] buttonArr, int i, Runnable runnable) {
        this.a = adminqActivity;
        this.b = buttonArr;
        this.c = i;
        this.d = runnable;
    }

    public void onClick(View view) {
        this.b[this.c].performClick();
        this.d.run();
    }
}
