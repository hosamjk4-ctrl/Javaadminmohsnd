package com.Admin.corsewasky;

import android.app.Activity;
import android.app.AlertDialog.Builder;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import defpackage.g;
import java.util.HashMap;

class n implements OnClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ int[] b;
    private final /* synthetic */ float c;
    private final /* synthetic */ Button[] d;
    private final /* synthetic */ Runnable e;
    private final /* synthetic */ String[] f;
    private final /* synthetic */ EditText g;
    private final /* synthetic */ EditText h;
    private final /* synthetic */ Activity i;
    private final /* synthetic */ HashMap j;
    private final /* synthetic */ HashMap k;
    private final /* synthetic */ HashMap l;
    private final /* synthetic */ String[] m;
    private final /* synthetic */ String[] n;
    private final /* synthetic */ long[] o;
    private final /* synthetic */ String[] p;
    private final /* synthetic */ boolean[] q;
    private final /* synthetic */ String[] r;
    private final /* synthetic */ String[] s;
    private final /* synthetic */ Runnable[] t;

    n(AdminqActivity adminqActivity, int[] iArr, float f, Button[] buttonArr, Runnable runnable, String[] strArr, EditText editText, EditText editText2, Activity activity, HashMap hashMap, HashMap hashMap2, HashMap hashMap3, String[] strArr2, String[] strArr3, long[] jArr, String[] strArr4, boolean[] zArr, String[] strArr5, String[] strArr6, Runnable[] runnableArr) {
        this.a = adminqActivity;
        this.b = iArr;
        this.c = f;
        this.d = buttonArr;
        this.e = runnable;
        this.f = strArr;
        this.g = editText;
        this.h = editText2;
        this.i = activity;
        this.j = hashMap;
        this.k = hashMap2;
        this.l = hashMap3;
        this.m = strArr2;
        this.n = strArr3;
        this.o = jArr;
        this.p = strArr4;
        this.q = zArr;
        this.r = strArr5;
        this.s = strArr6;
        this.t = runnableArr;
    }

    public void onClick(View view) {
        int id = view.getId();
        boolean z = true;
        if (id >= 201 && id <= 206) {
            this.b[0] = id - 201;
            for (id = 0; id < 6; id++) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(this.c * 18.0f);
                if (id == this.b[0]) {
                    gradientDrawable.setColors(new int[]{Color.parseColor("#E5C158"), Color.parseColor("#B89335")});
                    this.d[id].setTextColor(Color.parseColor("#11131C"));
                    this.d[id].setTypeface(null, 1);
                } else {
                    gradientDrawable.setColor(Color.parseColor("#131722"));
                    gradientDrawable.setStroke((int) (this.c * 1.0f), Color.parseColor("#2A3142"));
                    this.d[id].setTextColor(Color.parseColor("#D1D5DB"));
                    this.d[id].setTypeface(null, 0);
                }
                this.d[id].setBackground(gradientDrawable);
            }
            this.e.run();
        } else if (id == 106) {
            this.f[0] = this.g.getText().toString().trim().toLowerCase();
            this.e.run();
        } else if (id == 107) {
            String str = "";
            this.g.setText(str);
            this.f[0] = str;
            this.e.run();
        } else {
            String trim = this.h.getText().toString().trim();
            if (trim.isEmpty()) {
                Toast.makeText(this.i, "اختر مستخدم أولاً", 0).show();
                return;
            }
            if (!(this.j.containsKey(trim) && Boolean.TRUE.equals(this.j.get(trim)))) {
                z = false;
            }
            String str2 = "none";
            String a = this.k.containsKey(trim) ? (String) this.k.get(trim) : str2;
            long longValue = this.l.containsKey(trim) ? ((Long) this.l.get(trim)).longValue() : 0;
            if (id == 101) {
                new Builder(this.i).setTitle("اختر المدة").setItems(new String[]{"أسبوعي (7 أيام)", "شهري (30 يوم)", "سنوي (365 يوم)", "مدى الحياة ♾️"}, new m(this, this.m, trim, this.p, this.q, this.n, this.o, this.r, this.s, this.t, this.i)).show();
                return;
            }
            String str3 = "stop";
            String str4 = "pending";
            if (id == 102) {
                this.m[0] = trim;
                this.n[0] = str2;
                this.o[0] = 0;
                this.p[0] = str4;
                this.q[0] = z;
                this.r[0] = "تم إلغاء إشتراك";
                this.s[0] = str3;
                this.t[0].run();
                Toast.makeText(this.i, "تم إلغاء التفعيل ⛔", 0).show();
                return;
            }
            String str5 = "ok";
            if (id == 103) {
                this.m[0] = trim;
                this.p[0] = "active";
                this.q[0] = false;
                if (a.equals(str2) || a.equals("expired") || a.isEmpty() || (!a.equals("lifetime") && longValue <= System.currentTimeMillis())) {
                    this.n[0] = "monthly";
                    this.o[0] = System.currentTimeMillis() + 2592000000L;
                } else {
                    this.n[0] = a;
                    this.o[0] = longValue;
                }
                this.r[0] = "تم قبول طلب";
                this.s[0] = str5;
                this.t[0].run();
                Toast.makeText(this.i, "تمت الموافقة ✅", 0).show();
                return;
            }
            String str6 = "rejected";
            if (id == 104) {
                this.m[0] = trim;
                this.p[0] = str6;
                this.q[0] = z;
                this.n[0] = a;
                this.o[0] = longValue;
                this.r[0] = "تم رفض طلب";
                this.s[0] = str3;
                this.t[0].run();
                Toast.makeText(this.i, "تم الرفض ❌", 0).show();
                return;
            }
            if (id == 105) {
                this.m[0] = trim;
                this.q[0] = z ^ 1;
                this.p[0] = !z ? str6 : str4;
                this.n[0] = a;
                this.o[0] = longValue;
                this.r[0] = g.a(!z ? "jf6fqBiN+Z6V4OR0n6jg5ozs9ZaN+5+o" : "jf6fqBiM1Z+uGI35npXg5HSfqODmjOz1lo37n6g=");
                this.s[0] = !z ? "ban" : str5;
                this.t[0].run();
                Toast.makeText(this.i, g.a(!z ? "jf6fqBiN85+p4PiM/vWJdaTZt5M=" : "jf6fqBiM1Z+uGI3zn6ng+Iz+9Yl1ttqo"), 0).show();
            }
        }
    }
}
