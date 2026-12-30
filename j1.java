package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import defpackage.g;

class j1 implements OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ b0 b;
    private final /* synthetic */ Activity c;
    private final /* synthetic */ EditText d;
    private final /* synthetic */ String e;
    private final /* synthetic */ SharedPreferences f;

    j1(AdminqActivity adminqActivity, b0 b0Var, Activity activity, EditText editText, String str, SharedPreferences sharedPreferences) {
        this.a = adminqActivity;
        this.b = b0Var;
        this.c = activity;
        this.d = editText;
        this.e = str;
        this.f = sharedPreferences;
    }

    public void onClick(View view) {
        if ("device".equals(this.b.a)) {
            try {
                this.c.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://wa.me/201225292299")));
            } catch (Exception unused) {
            }
        } else if ("blocked".equals(this.b.a)) {
            this.c.finishAffinity();
        } else {
            String str = "|";
            if ("wrong".equals(this.b.a)) {
                String trim = this.d.getText().toString().trim();
                if (trim.length() > 0) {
                    b0 b0Var = this.b;
                    StringBuilder stringBuilder = new StringBuilder(trim);
                    stringBuilder.append(str);
                    stringBuilder.append(this.e);
                    b0Var.a(stringBuilder.toString());
                }
                return;
            }
            b0 b0Var2 = this.b;
            SharedPreferences sharedPreferences = this.f;
            String a = "key";
            StringBuilder stringBuilder2 = new StringBuilder(str);
            stringBuilder2.append(this.e);
            b0Var2.a(sharedPreferences.getString(a, stringBuilder2.toString()));
        }
    }
}
