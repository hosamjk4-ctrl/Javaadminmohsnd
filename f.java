/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.Typeface
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.graphics.drawable.GradientDrawable$Orientation
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.BaseAdapter
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.HashMap
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.Admin.corsewasky.h;
import java.util.ArrayList;
import java.util.HashMap;

class f
extends BaseAdapter {
    final /* synthetic */ h a;
    private final /* synthetic */ ArrayList b;
    private final /* synthetic */ HashMap c;
    private final /* synthetic */ HashMap d;
    private final /* synthetic */ HashMap e;
    private final /* synthetic */ HashMap f;
    private final /* synthetic */ HashMap g;
    private final /* synthetic */ Activity h;
    private final /* synthetic */ float i;

    f(h h2, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, HashMap hashMap3, HashMap hashMap4, HashMap hashMap5, Activity activity, float f2) {
        this.a = h2;
        this.b = arrayList;
        this.c = hashMap;
        this.d = hashMap2;
        this.e = hashMap3;
        this.f = hashMap4;
        this.g = hashMap5;
        this.h = activity;
        this.i = f2;
    }

    public int getCount() {
        return this.b.size();
    }

    public Object getItem(int n2) {
        return this.b.get(n2);
    }

    public long getItemId(int n2) {
        return n2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public View getView(int var1_1, View var2_2, ViewGroup var3_3) {
        block9 : {
            block8 : {
                var4_4 = (String)this.b.get(var1_1);
                var5_5 = (String)this.c.get((Object)var4_4);
                var6_6 = (String)this.d.get((Object)var4_4);
                var7_7 = (String)this.e.get((Object)var4_4);
                var8_8 = (String)this.f.get((Object)var4_4);
                var9_9 = (Integer)this.g.get((Object)var4_4);
                var10_10 = var9_9 != null && (16 & var9_9) != 0;
                var11_11 = var9_9 != null && (2 & var9_9) != 0;
                var12_12 = var9_9 != null && (8 & var9_9) != 0;
                if (!var10_10) break block8;
                var13_13 = "dmwHHwxhYw==";
                ** GOTO lbl22
            }
            if (!var12_12) break block9;
            var13_13 = "dmx2HwFmbQ==";
            ** GOTO lbl22
        }
        if (var11_11) {
            var14_14 = g.a("dmIDGHlnbA==");
        } else {
            var13_13 = "dmYHHglhZg==";
lbl22: // 3 sources:
            var14_14 = g.a(var13_13);
        }
        var15_15 = new LinearLayout((Context)this.h);
        var15_15.setOrientation(1);
        var16_16 = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{Color.parseColor((String)g.a("dmV+HHxnFg==")), Color.parseColor((String)g.a("dmV3HA1nZA=="))});
        var16_16.setCornerRadius(16.0f * this.i);
        var16_16.setStroke((int)(1.1f * this.i), Color.parseColor((String)var14_14));
        var15_15.setBackground((Drawable)var16_16);
        var17_17 = this.i;
        var15_15.setPadding((int)(var17_17 * 12.0f), (int)(var17_17 * 10.0f), (int)(var17_17 * 12.0f), (int)(var17_17 * 10.0f));
        var18_18 = new LinearLayout((Context)this.h);
        var18_18.setOrientation(0);
        var18_18.setGravity(16);
        var19_19 = new TextView((Context)this.h);
        if (var5_5 == null || var5_5.isEmpty()) {
            var20_20 = 1;
            var21_21 = g.a("AA==");
        } else {
            var20_20 = 1;
            var21_21 = var5_5.substring(0, var20_20).toUpperCase();
        }
        var19_19.setText((CharSequence)var21_21);
        var19_19.setTextSize(16.0f);
        var19_19.setTypeface(null, var20_20);
        var19_19.setTextColor(Color.parseColor((String)g.a("dhJzaX5sbQ==")));
        var19_19.setGravity(17);
        var22_22 = new GradientDrawable();
        var23_23 = g.a("dmZyHwhkbA==");
        var24_24 = var5_5;
        var22_22.setColor(Color.parseColor((String)var23_23));
        var22_22.setCornerRadius(22.0f * this.i);
        var22_22.setStroke((int)(1.2f * this.i), Color.parseColor((String)g.a("dhZ+FAtmYQ==")));
        var19_19.setBackground((Drawable)var22_22);
        var25_25 = this.i;
        var18_18.addView((View)var19_19, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams((int)(var25_25 * 40.0f), (int)(var25_25 * 40.0f)));
        var26_26 = new LinearLayout((Context)this.h);
        var26_26.setOrientation(1);
        var27_27 = this.i;
        var26_26.setPadding((int)(var27_27 * 10.0f), 0, (int)(var27_27 * 10.0f), 0);
        var28_28 = new TextView((Context)this.h);
        if (var24_24 == null || var24_24.isEmpty()) {
            var24_24 = g.a("jfyeguHdjcAN4PKM9fS9");
        }
        var29_29 = new StringBuilder(String.valueOf((Object)var24_24));
        var30_30 = var11_11 != false ? g.a("dbbavg==") : "";
        var29_29.append(var30_30);
        var28_28.setText((CharSequence)var29_29.toString());
        var28_28.setTextSize(14.5f);
        var28_28.setTypeface(null, 1);
        var28_28.setTextColor(-1);
        var26_26.addView((View)var28_28);
        var32_31 = new TextView((Context)this.h);
        if (var6_6 != null && !var6_6.isEmpty()) {
            var56_32 = new StringBuilder(g.a("pcvVsxg="));
            var56_32.append(var6_6);
            var33_33 = var56_32.toString();
        } else {
            var33_33 = g.a("jNCeihiM3p+l4PmM6Q3g5I3E9L0=");
        }
        var32_31.setText((CharSequence)var33_33);
        var32_31.setTextSize(11.5f);
        var32_31.setTextColor(Color.parseColor((String)g.a("dm0FbAsUEg==")));
        var26_26.addView((View)var32_31);
        var18_18.addView((View)var26_26, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(0, -2, 1.0f));
        var15_15.addView((View)var18_18);
        var34_34 = new LinearLayout((Context)this.h);
        var34_34.setOrientation(0);
        var35_35 = new LinearLayout.LayoutParams(-1, -2);
        var35_35.topMargin = (int)(8.0f * this.i);
        var36_36 = new TextView((Context)this.h);
        var37_37 = new StringBuilder(g.a("jfOfqeD4jOH0vI39fA0="));
        var38_38 = var7_7 == null ? g.a("jfOfq+D/jP71n43lZs+35g==") : var7_7;
        var37_37.append(var38_38);
        var36_36.setText((CharSequence)var37_37.toString());
        var36_36.setTextSize(10.5f);
        var40_39 = var10_10 != false ? "dhICbAwUEg==" : (var12_12 != false ? "dhIFbA0UYQ==" : (var11_11 != false ? "dmIDaA8XYw==" : "dhICaA5tFQ=="));
        var41_40 = g.a(var40_39);
        var36_36.setTextColor(Color.parseColor((String)var41_40));
        var42_41 = new GradientDrawable();
        var43_42 = var10_10 != false ? "dmYDHApkEg==" : (var12_12 != false ? "dmYCHA1kbQ==" : (var11_11 != false ? "dmV2HwBnZA==" : "dmZ+HwhkZg=="));
        var44_43 = g.a(var43_42);
        var42_41.setColor(Color.parseColor((String)var44_43));
        var42_41.setCornerRadius(14.0f * this.i);
        var42_41.setStroke((int)(1.0f * this.i), Color.parseColor((String)var14_14));
        var36_36.setBackground((Drawable)var42_41);
        var45_44 = this.i;
        var36_36.setPadding((int)(var45_44 * 10.0f), (int)(var45_44 * 4.0f), (int)(var45_44 * 10.0f), (int)(var45_44 * 4.0f));
        var34_34.addView((View)var36_36);
        var46_45 = new TextView((Context)this.h);
        var47_46 = new StringBuilder(g.a("jfOfqeDyjPL1ko3lnorh1m5m"));
        if (var8_8 == null) {
            var8_8 = g.a("je6fp+DkdJ+o4dSM//S8");
        }
        var47_46.append(var8_8);
        var46_45.setText((CharSequence)var47_46.toString());
        var46_45.setTextSize(10.5f);
        var46_45.setTextColor(Color.parseColor((String)g.a("dhJzaX5sbQ==")));
        var49_47 = new GradientDrawable();
        var49_47.setColor(Color.parseColor((String)g.a("dmZ0HH1kYQ==")));
        var49_47.setCornerRadius(14.0f * this.i);
        var49_47.setStroke((int)(1.0f * this.i), Color.parseColor((String)g.a("dmIDGHlnbA==")));
        var46_45.setBackground((Drawable)var49_47);
        var50_48 = this.i;
        var46_45.setPadding((int)(var50_48 * 10.0f), (int)(var50_48 * 4.0f), (int)(var50_48 * 10.0f), (int)(var50_48 * 4.0f));
        var51_49 = new LinearLayout.LayoutParams(-2, -2);
        var52_50 = this.i;
        var51_49.setMargins((int)(var52_50 * 6.0f), 0, (int)(var52_50 * 6.0f), 0);
        var34_34.addView((View)var46_45, (ViewGroup.LayoutParams)var51_49);
        var15_15.addView((View)var34_34, (ViewGroup.LayoutParams)var35_35);
        var53_51 = new TextView((Context)this.h);
        var54_52 = new StringBuilder(g.a("HBB8DQ=="));
        var54_52.append(var4_4);
        var53_51.setText((CharSequence)var54_52.toString());
        var53_51.setTextSize(10.5f);
        var53_51.setTextColor(Color.parseColor((String)g.a("dm1ybAsXbA==")));
        var53_51.setPadding(0, (int)(6.0f * this.i), 0, 0);
        var15_15.addView((View)var53_51);
        return var15_15;
    }
}

