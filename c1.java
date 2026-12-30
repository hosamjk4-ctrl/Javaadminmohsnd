package com.Admin.corsewasky;

import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;

class c1 implements OnTouchListener {
    final /* synthetic */ AdminqActivity a;

    c1(AdminqActivity adminqActivity) {
        this.a = adminqActivity;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        view.getParent().requestDisallowInterceptTouchEvent(true);
        return false;
    }
}
