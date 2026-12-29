/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.drawable.Drawable
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.TextView
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.text.SimpleDateFormat
 *  java.util.Date
 *  java.util.Locale
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.Admin.corsewasky;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.Admin.corsewasky.d;
import com.Admin.corsewasky.f0;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

class c
implements Runnable {
    final /* synthetic */ d a;
    private final /* synthetic */ LinearLayout b;
    private final /* synthetic */ JSONArray c;
    private final /* synthetic */ f0 d;
    private final /* synthetic */ String e;

    c(d d2, LinearLayout linearLayout, JSONArray jSONArray, f0 f02, String string) {
        this.a = d2;
        this.b = linearLayout;
        this.c = jSONArray;
        this.d = f02;
        this.e = string;
    }

    public void run() {
        this.b.removeAllViews();
        JSONArray jSONArray = this.c;
        if (jSONArray != null && jSONArray.length() != 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(g.a("LC0/VBUYGWtJXHUcDhdVOA=="), Locale.US);
            int n2 = 0;
            do {
                if (n2 >= this.c.length()) {
                    return;
                }
                JSONObject jSONObject = this.c.optJSONObject(n2);
                if (jSONObject != null) {
                    String string = jSONObject.optString(g.a("IS02SA=="));
                    LinearLayout linearLayout = this.d.j();
                    linearLayout.addView((View)this.d.k(simpleDateFormat.format(new Date(1000L * jSONObject.optLong(g.a("NCA=")))), 20.0f, -4887553, false), (ViewGroup.LayoutParams)this.d.e(-2.0f, -2.0f, 14.0f, 0.0f, 10.0f, 0.0f));
                    TextView textView = this.d.k(jSONObject.optString(g.a("ITE+WQ==")), 21.0f, -1, false);
                    int n3 = 1;
                    textView.setSingleLine((boolean)n3);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTextDirection(4);
                    textView.setGravity(5);
                    linearLayout.addView((View)textView, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(0, -2, 1.0f));
                    if (string.equals((Object)g.a("NzUo"))) {
                        n3 = 4;
                    } else if (string.equals((Object)g.a("JiApXQ=="))) {
                        n3 = 7;
                    }
                    f0 f02 = this.d;
                    int n4 = string.equals((Object)g.a("Oj8=")) ? -13901734 : -53700;
                    linearLayout.addView(f02.d(n3, n4), (ViewGroup.LayoutParams)this.d.e(28.0f, 28.0f, 14.0f, 0.0f, 14.0f, 0.0f));
                    linearLayout.setBackground(this.d.f(-15726556, -15726556, 1077552230, 8.0f));
                    this.b.addView((View)linearLayout, (ViewGroup.LayoutParams)this.d.e(-1.0f, 46.0f, 0.0f, 0.0f, 0.0f, 0.0f));
                }
                ++n2;
            } while (true);
        }
        LinearLayout linearLayout = this.b;
        f0 f03 = this.d;
        String string = this.c == null ? this.e : g.a("jNGfrOHfjPIN4PaNwPWMjeOehBiM0J6e4dI=");
        linearLayout.addView((View)f03.k(string, 21.0f, -6515787, false), (ViewGroup.LayoutParams)this.d.e(-1.0f, 184.0f, 0.0f, 0.0f, 0.0f, 0.0f));
    }
}

