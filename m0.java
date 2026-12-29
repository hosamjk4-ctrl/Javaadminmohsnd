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
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Context;
import android.webkit.ValueCallback;
import android.widget.Toast;
import com.Admin.corsewasky.n0;
import org.json.JSONObject;

class m0
implements ValueCallback {
    final /* synthetic */ n0 a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ Runnable[] c;

    m0(n0 n02, Activity activity, Runnable[] arrrunnable) {
        this.a = n02;
        this.b = activity;
        this.c = arrrunnable;
    }

    public void a(JSONObject jSONObject) {
        Activity activity = this.b;
        StringBuilder stringBuilder = new StringBuilder(g.a("jfOeh+HTjcT0vHWNwvS8jNGegODljc70uY3znocCdQ=="));
        stringBuilder.append(jSONObject.optInt(g.a("NjszQ0w=")));
        Toast.makeText((Context)activity, (CharSequence)stringBuilder.toString(), (int)0).show();
        this.c[0].run();
    }
}

