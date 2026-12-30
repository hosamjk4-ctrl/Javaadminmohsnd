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

class c implements Runnable {
    final /* synthetic */ d a;
    private final /* synthetic */ LinearLayout b;
    private final /* synthetic */ JSONArray c;
    private final /* synthetic */ f0 d;
    private final /* synthetic */ String e;

    c(d dVar, LinearLayout linearLayout, JSONArray jSONArray, f0 f0Var, String str) {
        this.a = dVar;
        this.b = linearLayout;
        this.c = jSONArray;
        this.d = f0Var;
        this.e = str;
    }

    public void run() {
        this.b.removeAllViews();
        JSONArray jSONArray = this.c;
        if (jSONArray == null || jSONArray.length() == 0) {
            String str;
            LinearLayout linearLayout = this.b;
            f0 f0Var = this.d;
            if (this.c == null) {
                str = this.e;
            } else {
                str = "مفيش أنشطة لسه";
            }
            linearLayout.addView(f0Var.k(str, 21.0f, -6515787, false), this.d.e(-1.0f, 184.0f, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US);
        for (int i = 0; i < this.c.length(); i++) {
            JSONObject optJSONObject = this.c.optJSONObject(i);
            if (optJSONObject != null) {
                int i2;
                String optString = optJSONObject.optString("type");
                LinearLayout j = this.d.j();
                j.addView(this.d.k(simpleDateFormat.format(new Date(optJSONObject.optLong("at") * 1000)), 20.0f, -4887553, false), this.d.e(-2.0f, -2.0f, 14.0f, 0.0f, 10.0f, 0.0f));
                TextView k = this.d.k(optJSONObject.optString("text"), 21.0f, -1, false);
                int i3 = 1;
                k.setSingleLine(true);
                k.setEllipsize(TruncateAt.END);
                k.setTextDirection(4);
                k.setGravity(5);
                j.addView(k, new LayoutParams(0, -2, 1.0f));
                if (optString.equals("ban")) {
                    i3 = 4;
                } else if (optString.equals("stop")) {
                    i3 = 7;
                }
                f0 f0Var2 = this.d;
                if (optString.equals("ok")) {
                    i2 = -13901734;
                } else {
                    i2 = -53700;
                }
                j.addView(f0Var2.d(i3, i2), this.d.e(28.0f, 28.0f, 14.0f, 0.0f, 14.0f, 0.0f));
                j.setBackground(this.d.f(-15726556, -15726556, 1077552230, 8.0f));
                this.b.addView(j, this.d.e(-1.0f, 46.0f, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        }
    }
}
