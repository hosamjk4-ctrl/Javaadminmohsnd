package com.Admin.corsewasky;

import android.app.Activity;
import android.webkit.ValueCallback;
import android.widget.Toast;
import org.json.JSONObject;

class g0 implements Runnable {
    final /* synthetic */ h0 a;
    private final /* synthetic */ JSONObject b;
    private final /* synthetic */ Activity c;
    private final /* synthetic */ String d;
    private final /* synthetic */ ValueCallback e;

    g0(h0 h0Var, JSONObject jSONObject, Activity activity, String str, ValueCallback valueCallback) {
        this.a = h0Var;
        this.b = jSONObject;
        this.c = activity;
        this.d = str;
        this.e = valueCallback;
    }

    public void run() {
        JSONObject jSONObject = this.b;
        if (jSONObject == null) {
            Toast.makeText(this.c, this.d, 1).show();
        } else {
            this.e.onReceiveValue(jSONObject);
        }
    }
}
