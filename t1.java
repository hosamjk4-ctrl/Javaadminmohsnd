package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Intent;

class t1 implements Runnable {
    final /* synthetic */ MainActivity a;
    private final /* synthetic */ Activity b;

    t1(MainActivity mainActivity, Activity activity) {
        this.a = mainActivity;
        this.b = activity;
    }

    public void run() {
        this.a.startActivity(new Intent(this.b, AdminqActivity.class));
        this.a.finish();
    }
}
