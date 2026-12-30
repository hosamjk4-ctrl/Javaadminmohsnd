package com.Admin.corsewasky;

import android.webkit.ValueCallback;
import org.json.JSONObject;

class q0 implements ValueCallback {
    final /* synthetic */ r0 a;
    private final /* synthetic */ Runnable b;

    q0(r0 r0Var, Runnable runnable) {
        this.a = r0Var;
        this.b = runnable;
    }

    /* renamed from: a */
    public void onReceiveValue(JSONObject jSONObject) {
        this.b.run();
    }
}
