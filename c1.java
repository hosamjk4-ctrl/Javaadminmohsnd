/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnTouchListener
 *  android.view.ViewParent
 *  java.lang.Object
 */
package com.Admin.corsewasky;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.Admin.corsewasky.AdminqActivity;

class c1
implements View.OnTouchListener {
    final /* synthetic */ AdminqActivity a;

    c1(AdminqActivity adminqActivity) {
        this.a = adminqActivity;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        view.getParent().requestDisallowInterceptTouchEvent(true);
        return false;
    }
}

