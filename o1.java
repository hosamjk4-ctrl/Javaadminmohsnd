/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.widget.Button
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.Admin.corsewasky;

import android.view.View;
import android.widget.Button;
import com.Admin.corsewasky.AdminqActivity;

class o1
implements View.OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ Button[] b;
    private final /* synthetic */ int c;
    private final /* synthetic */ Runnable d;

    o1(AdminqActivity adminqActivity, Button[] arrbutton, int n2, Runnable runnable) {
        this.a = adminqActivity;
        this.b = arrbutton;
        this.c = n2;
        this.d = runnable;
    }

    public void onClick(View view) {
        this.b[this.c].performClick();
        this.d.run();
    }
}

