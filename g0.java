/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.webkit.ValueCallback
 *  android.widget.Toast
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Context;
import android.webkit.ValueCallback;
import android.widget.Toast;
import com.Admin.corsewasky.h0;
import org.json.JSONObject;

class g0
implements Runnable {
    final /* synthetic */ h0 a;
    private final /* synthetic */ JSONObject b;
    private final /* synthetic */ Activity c;
    private final /* synthetic */ String d;
    private final /* synthetic */ ValueCallback e;

    g0(h0 h02, JSONObject jSONObject, Activity activity, String string, ValueCallback valueCallback) {
        this.a = h02;
        this.b = jSONObject;
        this.c = activity;
        this.d = string;
        this.e = valueCallback;
    }

    public void run() {
        JSONObject jSONObject = this.b;
        if (jSONObject == null) {
            Toast.makeText((Context)this.c, (CharSequence)this.d, (int)1).show();
            return;
        }
        this.e.onReceiveValue((Object)jSONObject);
    }
}

