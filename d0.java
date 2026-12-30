package com.Admin.corsewasky;

import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;

class d0 implements OnTouchListener {
    final /* synthetic */ f0 a;

    d0(f0 f0Var) {
        this.a = f0Var;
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
