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
 *  android.graphics.Color
 *  android.graphics.Typeface
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.text.Editable
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.widget.Button
 *  android.widget.EditText
 *  android.widget.Toast
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.util.HashMap
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.Admin.corsewasky.AdminqActivity;
import com.Admin.corsewasky.m;
import java.util.HashMap;

class n
implements View.OnClickListener {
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

    n(AdminqActivity adminqActivity, int[] arrn, float f2, Button[] arrbutton, Runnable runnable, String[] arrstring, EditText editText, EditText editText2, Activity activity, HashMap hashMap, HashMap hashMap2, HashMap hashMap3, String[] arrstring2, String[] arrstring3, long[] arrl, String[] arrstring4, boolean[] arrbl, String[] arrstring5, String[] arrstring6, Runnable[] arrrunnable) {
        this.a = adminqActivity;
        this.b = arrn;
        this.c = f2;
        this.d = arrbutton;
        this.e = runnable;
        this.f = arrstring;
        this.g = editText;
        this.h = editText2;
        this.i = activity;
        this.j = hashMap;
        this.k = hashMap2;
        this.l = hashMap3;
        this.m = arrstring2;
        this.n = arrstring3;
        this.o = arrl;
        this.p = arrstring4;
        this.q = arrbl;
        this.r = arrstring5;
        this.s = arrstring6;
        this.t = arrrunnable;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onClick(View view) {
        int n2 = view.getId();
        int n3 = 1;
        if (n2 < 201 || n2 > 206) {
            if (n2 == 106) {
                this.f[0] = this.g.getText().toString().trim().toLowerCase();
                this.e.run();
                return;
            }
            if (n2 == 107) {
                this.g.setText((CharSequence)"");
                this.f[0] = "";
                this.e.run();
                return;
            }
            String string = this.h.getText().toString().trim();
            if (string.isEmpty()) {
                Toast.makeText((Context)this.i, (CharSequence)g.a("jfOeg+D/jPcN4dCM9fWSjfqeguHQdJ6O4d2NwvWfjN8="), (int)0).show();
                return;
            }
            if (!this.j.containsKey((Object)string) || !Boolean.TRUE.equals(this.j.get((Object)string))) {
                n3 = 0;
            }
            String string2 = this.k.containsKey((Object)string) ? (String)this.k.get((Object)string) : g.a("OzsoSA==");
            long l2 = this.l.containsKey((Object)string) ? (Long)this.l.get((Object)string) : 0L;
            if (n2 == 101) {
                CharSequence[] arrcharSequence = new String[]{g.a("jfeenuD9jc71gYzeZgUPdYzl9LKN85+oEQ=="), g.a("jeCfquDkjcwNEGZkZvSyjNyfqBE="), g.a("jeefq+HdjcwNEGZicw3h343O9L18"), g.a("jNGeguHcdJ6K4dGM6/SyjfOehBi3zfjCgNo=")};
                new AlertDialog.Builder((Context)this.i).setTitle((CharSequence)g.a("jfOeg+D/jPcN4PKNwvS9jfuehA==")).setItems(arrcharSequence, (DialogInterface.OnClickListener)new m(this, this.m, string, this.p, this.q, this.n, this.o, this.r, this.s, this.t, this.i)).show();
                return;
            }
            if (n2 == 102) {
                this.m[0] = string;
                this.n[0] = g.a("OzsoSA==");
                this.o[0] = 0L;
                this.p[0] = g.a("JTEoSVE7Mw==");
                this.q[0] = n3;
                this.r[0] = g.a("jf6fqBiN8Z+p4O+M4fWZdYzj9YyN/p6c4PKNxQ==");
                this.s[0] = g.a("JiApXQ==");
                this.t[0].run();
                Toast.makeText((Context)this.i, (CharSequence)g.a("jf6fqBiN8Z+p4O+M4fWZdYzh9LyN/p+s4OyNzPS8dbbduQ=="), (int)0).show();
                return;
            }
            if (n2 == 103) {
                this.m[0] = string;
                this.p[0] = g.a("NDcyRE4w");
                this.q[0] = false;
                if (!(string2.equals((Object)g.a("OzsoSA==")) || string2.equals((Object)g.a("MCw2REowMA==")) || string2.isEmpty() || !string2.equals((Object)g.a("OT0gSEw8OSM=")) && l2 <= System.currentTimeMillis())) {
                    this.n[0] = string2;
                    this.o[0] = l2;
                } else {
                    this.n[0] = g.a("ODsoWVA5LQ==");
                    this.o[0] = 2592000000L + System.currentTimeMillis();
                }
                this.r[0] = g.a("jf6fqBiM1p6F4d2Nwg3g4o3C9ZA=");
                this.s[0] = g.a("Oj8=");
                this.t[0].run();
                Toast.makeText((Context)this.i, (CharSequence)g.a("jf6fqOD/dJ6K4dGNw/SwjfOfrOHXjO8N2snR"), (int)0).show();
                return;
            }
            if (n2 == 104) {
                this.m[0] = string;
                this.p[0] = g.a("JzEsSFshMSI=");
                this.q[0] = n3;
                this.n[0] = string2;
                this.o[0] = l2;
                this.r[0] = g.a("jf6fqBiN5Z+s4ON0nprh0Yzu");
                this.s[0] = g.a("JiApXQ==");
                this.t[0].run();
                Toast.makeText((Context)this.i, (CharSequence)g.a("jf6fqBiN85+p4OSNx/WOdbbboQ=="), (int)0).show();
                return;
            }
            if (n2 == 105) {
                this.m[0] = string;
                this.q[0] = n3 ^ 1;
                String[] arrstring = this.p;
                String string3 = n3 == 0 ? g.a("JzEsSFshMSI=") : g.a("JTEoSVE7Mw==");
                arrstring[0] = string3;
                this.n[0] = string2;
                this.o[0] = l2;
                String[] arrstring2 = this.r;
                String string4 = n3 == 0 ? "jf6fqBiN+Z6V4OR0n6jg5ozs9ZaN+5+o" : "jf6fqBiM1Z+uGI35npXg5HSfqODmjOz1lo37n6g=";
                String string5 = g.a(string4);
                arrstring2[0] = string5;
                String[] arrstring3 = this.s;
                String string6 = n3 == 0 ? g.a("NzUo") : g.a("Oj8=");
                arrstring3[0] = string6;
                this.t[0].run();
                Activity activity = this.i;
                String string7 = n3 == 0 ? "jf6fqBiN85+p4PiM/vWJdaTZt5M=" : "jf6fqBiM1Z+uGI3zn6ng+Iz+9Yl1ttqo";
                String string8 = g.a(string7);
                Toast.makeText((Context)activity, (CharSequence)string8, (int)0).show();
            }
            return;
        }
        this.b[0] = n2 - 201;
        int n4 = 0;
        do {
            if (n4 >= 6) {
                this.e.run();
                return;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(18.0f * this.c);
            if (n4 == this.b[0]) {
                gradientDrawable.setColors(new int[]{Color.parseColor((String)g.a("dhFzbglgbA==")), Color.parseColor((String)g.a("dhZ+FAtmYQ=="))});
                this.d[n4].setTextColor(Color.parseColor((String)g.a("dmV3HAtkFw==")));
                this.d[n4].setTypeface(null, n3);
            } else {
                gradientDrawable.setColor(Color.parseColor((String)g.a("dmV1HA9nZg==")));
                gradientDrawable.setStroke((int)(1.0f * this.c), Color.parseColor((String)g.a("dmYHHglhZg==")));
                this.d[n4].setTextColor(Color.parseColor((String)g.a("dhB3aQ0RFg==")));
                this.d[n4].setTypeface(null, 0);
            }
            this.d[n4].setBackground((Drawable)gradientDrawable);
            ++n4;
        } while (true);
    }
}

