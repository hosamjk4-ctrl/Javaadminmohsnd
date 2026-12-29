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
import com.Admin.corsewasky.o0;
import org.json.JSONObject;

class l0
implements ValueCallback {
    final /* synthetic */ o0 a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ Runnable[] c;
    private final /* synthetic */ Runnable d;

    l0(o0 o02, Activity activity, Runnable[] arrrunnable, Runnable runnable) {
        this.a = o02;
        this.b = activity;
        this.c = arrrunnable;
        this.d = runnable;
    }

    public void a(JSONObject jSONObject) {
        Toast.makeText((Context)this.b, (CharSequence)jSONObject.optString(g.a("OCch"), g.a("jf6fqBiN85+p4PKM9fWSjeWegeDyjP8N2snR")), (int)1).show();
        this.c[0].run();
        this.d.run();
    }
}

