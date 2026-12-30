package com.Admin.corsewasky;

import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;

class b implements OnTouchListener {
    final /* synthetic */ AdminqActivity a;

    b(AdminqActivity adminqActivity) {
        this.a = adminqActivity;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        view.getParent().requestDisallowInterceptTouchEvent(true);
        return false;
    }
}
