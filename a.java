/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.KeyEvent
 *  android.view.View
 *  android.widget.TextView
 *  android.widget.TextView$OnEditorActionListener
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.Admin.corsewasky;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.Admin.corsewasky.AdminqActivity;

class a
implements TextView.OnEditorActionListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ View b;
    private final /* synthetic */ Runnable c;

    a(AdminqActivity adminqActivity, View view, Runnable runnable) {
        this.a = adminqActivity;
        this.b = view;
        this.c = runnable;
    }

    public boolean onEditorAction(TextView textView, int n2, KeyEvent keyEvent) {
        this.b.performClick();
        this.c.run();
        return true;
    }
}

