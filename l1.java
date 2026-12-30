package com.Admin.corsewasky;

import android.app.Activity;
import android.app.AlertDialog.Builder;
import android.view.View;
import android.view.View.OnClickListener;
import defpackage.g;

class l1 implements OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ Activity b;

    l1(AdminqActivity adminqActivity, Activity activity) {
        this.a = adminqActivity;
        this.b = activity;
    }

    public void onClick(View view) {
        new Builder(this.b).setMessage("تسجيل الخروج من لوحة التحكم؟").setPositiveButton("خروج", new k1(this, this.b)).setNegativeButton("إلغاء", null).show();
    }
}
