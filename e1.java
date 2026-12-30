package com.Admin.corsewasky;

import android.text.TextUtils.TruncateAt;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import defpackage.g;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

class e1 implements Runnable {
    final /* synthetic */ f1 a;
    private final /* synthetic */ LinearLayout b;
    private final /* synthetic */ JSONArray c;
    private final /* synthetic */ f0 d;

    e1(f1 f1Var, LinearLayout linearLayout, JSONArray jSONArray, f0 f0Var) {
        this.a = f1Var;
        this.b = linearLayout;
        this.c = jSONArray;
        this.d = f0Var;
    }

    public void run() {
        int i;
        this.b.removeAllViews();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US);
        int i2 = 0;
        if (this.c != null) {
            int i3 = 0;
            i = 0;
            while (i3 < this.c.length()) {
                JSONObject optJSONObject = this.c.optJSONObject(i3);
                if (optJSONObject != null) {
                    String[] split = optJSONObject.optString("text").split("\\|");
                    if (split.length < 2) {
                        continue;
                    } else {
                        String trim;
                        int i4;
                        int i5;
                        int i6;
                        String trim2 = split[i2].trim();
                        String str = "";
                        if (split.length > 1) {
                            trim = split[1].trim();
                        } else {
                            trim = str;
                        }
                        if (split.length > 2) {
                            str = split[2].trim();
                        }
                        boolean equals = "ban".equals(optJSONObject.optString("type"));
                        LinearLayout b = this.d.b();
                        f0 f0Var = this.d;
                        int i7 = -15726556;
                        if (equals) {
                            i4 = -14021870;
                        } else {
                            i4 = -15726556;
                        }
                        if (equals) {
                            i7 = -14021870;
                        }
                        if (equals) {
                            i5 = -3593654;
                        } else {
                            i5 = 1077552230;
                        }
                        b.setBackground(f0Var.f(i4, i7, i5, 10.0f));
                        LinearLayout j = this.d.j();
                        f0Var = this.d;
                        if (equals) {
                            i5 = 4;
                        } else {
                            i5 = 1;
                        }
                        if (equals) {
                            i6 = -53700;
                        } else {
                            i6 = -13901734;
                        }
                        j.addView(f0Var.d(i5, i6), this.d.e(26.0f, 26.0f, 10.0f, 0.0f, 10.0f, 0.0f));
                        TextView k = this.d.k(trim2, 20.0f, -1, true);
                        k.setSingleLine(true);
                        k.setEllipsize(TruncateAt.END);
                        k.setTextDirection(4);
                        k.setGravity(5);
                        j.addView(k, new LayoutParams(0, -2, 1.0f));
                        j.addView(this.d.k(simpleDateFormat.format(new Date(optJSONObject.optLong("at") * 1000)), 16.0f, -4887553, false), this.d.e(-2.0f, -2.0f, 0.0f, 0.0f, 10.0f, 0.0f));
                        b.addView(j, this.d.e(-1.0f, -2.0f, 10.0f, 8.0f, 10.0f, 2.0f));
                        j = this.d.j();
                        f0 f0Var2 = this.d;
                        StringBuilder stringBuilder = new StringBuilder("🌐 ");
                        if (trim.length() <= 0) {
                            trim = "—";
                        }
                        stringBuilder.append(trim);
                        j.addView(f0Var2.k(stringBuilder.toString(), 18.0f, -3946016, false), this.d.e(-2.0f, -2.0f, 10.0f, 0.0f, 16.0f, 0.0f));
                        f0Var2 = this.d;
                        stringBuilder = new StringBuilder("📱 ");
                        if (str.length() <= 0) {
                            str = "غير معروف";
                        }
                        stringBuilder.append(str);
                        j.addView(f0Var2.k(stringBuilder.toString(), 18.0f, -3946016, false), this.d.e(-2.0f, -2.0f, 0.0f, 0.0f, 10.0f, 0.0f));
                        b.addView(j, this.d.e(-1.0f, -2.0f, 10.0f, 0.0f, 10.0f, 8.0f));
                        this.b.addView(b, this.d.e(-1.0f, -2.0f, 0.0f, 0.0f, 0.0f, 8.0f));
                        i++;
                        if (i >= 20) {
                            break;
                        }
                    }
                }
                i3++;
                i2 = 0;
            }
        } else {
            i = 0;
        }
        if (i == 0) {
            this.b.addView(this.d.k("مفيش محاولات اختراق لسه", 21.0f, -6515787, false), this.d.e(-1.0f, 184.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        }
    }
}
