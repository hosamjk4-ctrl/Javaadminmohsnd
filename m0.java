package com.Admin.corsewasky;

import android.app.Activity;
import android.webkit.ValueCallback;
import android.widget.Toast;
import defpackage.g;
import org.json.JSONObject;

class m0 implements ValueCallback {
    final /* synthetic */ n0 a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ Runnable[] c;

    m0(n0 n0Var, Activity activity, Runnable[] runnableArr) {
        this.a = n0Var;
        this.b = activity;
        this.c = runnableArr;
    }

    /* renamed from: a */
    public void onReceiveValue(JSONObject jSONObject) {
        Activity activity = this.b;
        StringBuilder stringBuilder = new StringBuilder("اتنقل للمحذوفات: ");
        stringBuilder.append(jSONObject.optInt("count"));
        Toast.makeText(activity, stringBuilder.toString(), 0).show();
        this.c[0].run();
    }
}
