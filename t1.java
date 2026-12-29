/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.Admin.corsewasky.AdminqActivity;
import com.Admin.corsewasky.MainActivity;

class t1
implements Runnable {
    final /* synthetic */ MainActivity a;
    private final /* synthetic */ Activity b;

    t1(MainActivity mainActivity, Activity activity) {
        this.a = mainActivity;
        this.b = activity;
    }

    public void run() {
        this.a.startActivity(new Intent((Context)this.b, AdminqActivity.class));
        this.a.finish();
    }
}

