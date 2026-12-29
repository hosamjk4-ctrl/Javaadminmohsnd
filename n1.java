/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.view.View$OnClickListener
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.Admin.corsewasky;

import android.view.View;
import com.Admin.corsewasky.AdminqActivity;

class n1
implements View.OnClickListener {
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

