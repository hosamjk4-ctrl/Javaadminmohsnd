/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.widget.Toast
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.Toast;
import com.Admin.corsewasky.AdminqActivity;

class o
implements View.OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ Runnable[] b;
    private final /* synthetic */ Activity c;

    o(AdminqActivity adminqActivity, Runnable[] arrrunnable, Activity activity) {
        this.a = adminqActivity;
        this.b = arrrunnable;
        this.c = activity;
    }

    public void onClick(View view) {
        this.b[0].run();
        Toast.makeText((Context)this.c, (CharSequence)g.a("jfieiuDkjcwN4PKNwvWSjfmeguHfjO0DFns="), (int)0).show();
    }
}

