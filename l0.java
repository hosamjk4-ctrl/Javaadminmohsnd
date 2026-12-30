package com.Admin.corsewasky;

import android.app.Activity;
import android.webkit.ValueCallback;
import android.widget.Toast;
import defpackage.g;
import org.json.JSONObject;

class l0 implements ValueCallback {
    final /* synthetic */ o0 a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ Runnable[] c;
    private final /* synthetic */ Runnable d;

    l0(o0 o0Var, Activity activity, Runnable[] runnableArr, Runnable runnable) {
        this.a = o0Var;
        this.b = activity;
        this.c = runnableArr;
        this.d = runnable;
    }

    /* renamed from: a */
    public void onReceiveValue(JSONObject jSONObject) {
        Toast.makeText(this.b, jSONObject.optString("msg", "تم الاسترجاع ✅"), 1).show();
        this.c[0].run();
        this.d.run();
    }
}
