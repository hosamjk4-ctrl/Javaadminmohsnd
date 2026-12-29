/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.view.View$OnClickListener
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.Admin.corsewasky;

import android.view.View;
import com.Admin.corsewasky.AdminqActivity;

class b1
implements View.OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ String[] b;
    private final /* synthetic */ Runnable c;

    b1(AdminqActivity adminqActivity, String[] arrstring, Runnable runnable) {
        this.a = adminqActivity;
        this.b = arrstring;
        this.c = runnable;
    }

    public void onClick(View view) {
        this.b[0] = g.a("ZA==");
        this.c.run();
    }
}

