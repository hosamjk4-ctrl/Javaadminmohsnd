package com.Admin.corsewasky;

import android.app.Activity;
import android.app.AlertDialog.Builder;
import android.webkit.ValueCallback;
import android.widget.Toast;
import defpackage.g;
import org.json.JSONArray;
import org.json.JSONObject;

class k0 implements ValueCallback {
    final /* synthetic */ o0 a;
    private final /* synthetic */ Activity b;
    private final /* synthetic */ String c;

    k0(o0 o0Var, Activity activity, String str) {
        this.a = o0Var;
        this.b = activity;
        this.c = str;
    }

    /* renamed from: b */
    public void onReceiveValue(JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("items");
        int i = 0;
        if (optJSONArray == null || optJSONArray.length() == 0) {
            Toast.makeText(this.b, "المحذوفات فاضية", 0).show();
            return;
        }
        String[] strArr = new String[optJSONArray.length()];
        String[] strArr2 = new String[optJSONArray.length()];
        while (i < optJSONArray.length()) {
            strArr[i] = optJSONArray.optJSONObject(i).optString("label");
            strArr2[i] = optJSONArray.optJSONObject(i).optString("id");
            i++;
        }
        Builder builder = new Builder(this.b);
        builder.setTitle("المحذوفات (دوس للاسترجاع)");
        builder.setItems(strArr, new i0(this, this.c, strArr2));
        if (this.c.equals("activity")) {
            builder.setPositiveButton("استرجاع الكل", new j0(this, this.c));
        }
        builder.setNegativeButton("إغلاق", null).show();
    }
}
