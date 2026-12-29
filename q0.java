/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.webkit.ValueCallback
 *  java.lang.Object
 *  java.lang.Runnable
 *  org.json.JSONObject
 */
package com.Admin.corsewasky;

import android.webkit.ValueCallback;
import com.Admin.corsewasky.r0;
import org.json.JSONObject;

class q0
implements ValueCallback {
    final /* synthetic */ r0 a;
    private final /* synthetic */ Runnable b;

    q0(r0 r02, Runnable runnable) {
        this.a = r02;
        this.b = runnable;
    }

    public void a(JSONObject jSONObject) {
        this.b.run();
    }
}

