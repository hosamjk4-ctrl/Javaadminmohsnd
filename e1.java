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
 *  java.lang.StringBuilder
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
import com.Admin.corsewasky.f0;
import com.Admin.corsewasky.f1;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

class e1
implements Runnable {
    final /* synthetic */ f1 a;
    private final /* synthetic */ LinearLayout b;
    private final /* synthetic */ JSONArray c;
    private final /* synthetic */ f0 d;

    e1(f1 f12, LinearLayout linearLayout, JSONArray jSONArray, f0 f02) {
        this.a = f12;
        this.b = linearLayout;
        this.c = jSONArray;
        this.d = f02;
    }

    public void run() {
        int n2;
        this.b.removeAllViews();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(g.a("LC0/VBUYGWtJXHUcDhdVOA=="), Locale.US);
        if (this.c != null) {
            n2 = 0;
            for (int i2 = 0; i2 < this.c.length(); ++i2) {
                String[] arrstring;
                JSONObject jSONObject = this.c.optJSONObject(i2);
                if (jSONObject == null || (arrstring = jSONObject.optString(g.a("ITE+WQ==")).split(g.a("CSg="))).length < 2) continue;
                String string = arrstring[0].trim();
                int n3 = arrstring.length;
                String string2 = "";
                String string3 = n3 > 1 ? arrstring[1].trim() : string2;
                if (arrstring.length > 2) {
                    string2 = arrstring[2].trim();
                }
                boolean bl = g.a("NzUo").equals((Object)jSONObject.optString(g.a("IS02SA==")));
                LinearLayout linearLayout = this.d.b();
                f0 f02 = this.d;
                int n4 = -15726556;
                int n5 = bl ? -14021870 : -15726556;
                if (bl) {
                    n4 = -14021870;
                }
                int n6 = bl ? -3593654 : 1077552230;
                linearLayout.setBackground(f02.f(n5, n4, n6, 10.0f));
                LinearLayout linearLayout2 = this.d.j();
                f0 f03 = this.d;
                int n7 = bl ? 4 : 1;
                int n8 = bl ? -53700 : -13901734;
                linearLayout2.addView(f03.d(n7, n8), (ViewGroup.LayoutParams)this.d.e(26.0f, 26.0f, 10.0f, 0.0f, 10.0f, 0.0f));
                TextView textView = this.d.k(string, 20.0f, -1, true);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setTextDirection(4);
                textView.setGravity(5);
                linearLayout2.addView((View)textView, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(0, -2, 1.0f));
                linearLayout2.addView((View)this.d.k(simpleDateFormat.format(new Date(1000L * jSONObject.optLong(g.a("NCA=")))), 16.0f, -4887553, false), (ViewGroup.LayoutParams)this.d.e(-2.0f, -2.0f, 0.0f, 0.0f, 10.0f, 0.0f));
                linearLayout.addView((View)linearLayout2, (ViewGroup.LayoutParams)this.d.e(-1.0f, -2.0f, 10.0f, 8.0f, 10.0f, 2.0f));
                LinearLayout linearLayout3 = this.d.j();
                f0 f04 = this.d;
                StringBuilder stringBuilder = new StringBuilder(g.a("pcvKvRg="));
                if (string3.length() <= 0) {
                    string3 = g.a("t9TS");
                }
                stringBuilder.append(string3);
                linearLayout3.addView((View)f04.k(stringBuilder.toString(), 18.0f, -3946016, false), (ViewGroup.LayoutParams)this.d.e(-2.0f, -2.0f, 10.0f, 0.0f, 16.0f, 0.0f));
                f0 f05 = this.d;
                StringBuilder stringBuilder2 = new StringBuilder(g.a("pcvVnBg="));
                if (string2.length() <= 0) {
                    string2 = g.a("je6fp+DkdJ+o4OyM9/SwjNU=");
                }
                stringBuilder2.append(string2);
                linearLayout3.addView((View)f05.k(stringBuilder2.toString(), 18.0f, -3946016, false), (ViewGroup.LayoutParams)this.d.e(-2.0f, -2.0f, 0.0f, 0.0f, 10.0f, 0.0f));
                linearLayout.addView((View)linearLayout3, (ViewGroup.LayoutParams)this.d.e(-1.0f, -2.0f, 10.0f, 0.0f, 10.0f, 8.0f));
                this.b.addView((View)linearLayout, (ViewGroup.LayoutParams)this.d.e(-1.0f, -2.0f, 0.0f, 0.0f, 0.0f, 8.0f));
                if (++n2 < 20) {
                    continue;
                }
                break;
            }
        } else {
            n2 = 0;
        }
        if (n2 == 0) {
            this.b.addView((View)this.d.k(g.a("jNGfrOHfjPIN4dCM6/WfjNyfqeDyjOwN4PKM6PWSjeWeiuHXdJ+p4OaNwQ=="), 21.0f, -6515787, false), (ViewGroup.LayoutParams)this.d.e(-1.0f, 184.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        }
    }
}

