/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.AlertDialog
 *  android.app.AlertDialog$Builder
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnClickListener
 *  android.webkit.ValueCallback
 *  android.widget.Toast
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.webkit.ValueCallback;
import android.widget.Toast;
import com.Admin.corsewasky.i0;
import com.Admin.corsewasky.j0;
import com.Admin.corsewasky.o0;
import org.json.JSONArray;
import org.json.JSONObject;

class k0
implements ValueCallback {
    final /* synthetic */ o0 a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ String c;

    k0(o0 o02, Activity activity, String string) {
        this.a = o02;
        this.b = activity;
        this.c = string;
    }

    static /* synthetic */ o0 a(k0 k02) {
        return k02.a;
    }

    public void b(JSONObject jSONObject) {
        JSONArray jSONArray = jSONObject.optJSONArray(g.a("PCAjQEs="));
        int n2 = 0;
        if (jSONArray != null && jSONArray.length() != 0) {
            CharSequence[] arrcharSequence = new String[jSONArray.length()];
            String[] arrstring = new String[jSONArray.length()];
            do {
                if (n2 >= jSONArray.length()) {
                    AlertDialog.Builder builder = new AlertDialog.Builder((Context)this.b);
                    builder.setTitle((CharSequence)g.a("jfOfqeHQjOv1iIzcn6zg8ozsDRCN+5+l4OZ0n6nh0Yzh9YuN/p6c4PmM4fWBfA=="));
                    builder.setItems(arrcharSequence, (DialogInterface.OnClickListener)new i0(this, this.c, arrstring));
                    if (this.c.equals((Object)g.a("NDcyRE48ID8="))) {
                        builder.setPositiveButton((CharSequence)g.a("jfOenuD/jPf1lI3znpQYjfOfqeHWjcI="), (DialogInterface.OnClickListener)new j0(this, this.c));
                    }
                    builder.setNegativeButton((CharSequence)g.a("jfGel+HRjOH0ug=="), null).show();
                    return;
                }
                arrcharSequence[n2] = jSONArray.optJSONObject(n2).optString(g.a("OTUkSFQ="));
                arrstring[n2] = jSONArray.optJSONObject(n2).optString(g.a("PDA="));
                ++n2;
            } while (true);
        }
        Toast.makeText((Context)this.b, (CharSequence)g.a("jfOfqeHQjOv1iIzcn6zg8ozsDeHUjOH1jozenoQ="), (int)0).show();
    }
}

