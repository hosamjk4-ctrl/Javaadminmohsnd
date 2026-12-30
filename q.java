package com.Admin.corsewasky;

import android.widget.TextView;
import defpackage.g;

class q implements Runnable {
    final /* synthetic */ s a;
    private final /* synthetic */ TextView b;

    q(s sVar, TextView textView) {
        this.a = sVar;
        this.b = textView;
    }

    public void run() {
        this.b.setText("● تعذر الاتصال بالسيرفر");
        this.b.setVisibility(0);
    }
}
