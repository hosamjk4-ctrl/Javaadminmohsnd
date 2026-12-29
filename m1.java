/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.res.Resources
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.util.DisplayMetrics
 *  android.view.Window
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.Window;
import com.Admin.corsewasky.AdminqActivity;

class m1
implements Runnable {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ Dialog b;
    private final /* synthetic */ Activity c;

    m1(AdminqActivity adminqActivity, Dialog dialog, Activity activity) {
        this.a = adminqActivity;
        this.b = dialog;
        this.c = activity;
    }

    public void run() {
        this.b.show();
        if (this.b.getWindow() != null) {
            this.b.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
            this.b.getWindow().setLayout((int)(0.96f * (float)this.c.getResources().getDisplayMetrics().widthPixels), -2);
        }
    }
}

