/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnTouchListener
 *  java.lang.Object
 */
package com.Admin.corsewasky;

import android.view.MotionEvent;
import android.view.View;
import com.Admin.corsewasky.f0;

class d0
implements View.OnTouchListener {
    final /* synthetic */ f0 a;

    d0(f0 f02) {
        this.a = f02;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            view.setAlpha(0.6f);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            view.setAlpha(1.0f);
        }
        return false;
    }
}

