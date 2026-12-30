package com.Admin.corsewasky;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import android.widget.TextView.OnEditorActionListener;

class a implements OnEditorActionListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ View b;
    private final /* synthetic */ Runnable c;

    a(AdminqActivity adminqActivity, View view, Runnable runnable) {
        this.a = adminqActivity;
        this.b = view;
        this.c = runnable;
    }

    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        this.b.performClick();
        this.c.run();
        return true;
    }
}
