package com.Admin.corsewasky;

import android.app.Activity;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.HashMap;

class f extends BaseAdapter {
    final /* synthetic */ h a;
    private final /* synthetic */ ArrayList b;
    private final /* synthetic */ HashMap c;
    private final /* synthetic */ HashMap d;
    private final /* synthetic */ HashMap e;
    private final /* synthetic */ HashMap f;
    private final /* synthetic */ HashMap g;
    private final /* synthetic */ Activity h;
    private final /* synthetic */ float i;

    f(h hVar, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, HashMap hashMap3, HashMap hashMap4, HashMap hashMap5, Activity activity, float f) {
        this.a = hVar;
        this.b = arrayList;
        this.c = hashMap;
        this.d = hashMap2;
        this.e = hashMap3;
        this.f = hashMap4;
        this.g = hashMap5;
        this.h = activity;
        this.i = f;
    }

    public int getCount() {
        return this.b.size();
    }

    public Object getItem(int i) {
        return this.b.get(i);
    }

    public long getItemId(int i) {
        return (long) i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x01aa  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x01a3  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x024d  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0246  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0267  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0260  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0289  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0282  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x02e1  */
    public android.view.View getView(int r21, android.view.View r22, android.view.ViewGroup r23) {
        /*
        r20 = this;
        r0 = r20;
        r1 = r0.b;
        r2 = r21;
        r1 = r1.get(r2);
        r1 = (java.lang.String) r1;
        r2 = r0.c;
        r2 = r2.get(r1);
        r2 = (java.lang.String) r2;
        r3 = r0.d;
        r3 = r3.get(r1);
        r3 = (java.lang.String) r3;
        r4 = r0.e;
        r4 = r4.get(r1);
        r4 = (java.lang.String) r4;
        r5 = r0.f;
        r5 = r5.get(r1);
        r5 = (java.lang.String) r5;
        r6 = r0.g;
        r6 = r6.get(r1);
        r6 = (java.lang.Integer) r6;
        r7 = 16;
        r8 = 1;
        if (r6 == 0) goto L_0x0042;
    L_0x0039:
        r10 = r6.intValue();
        r10 = r10 & r7;
        if (r10 == 0) goto L_0x0042;
    L_0x0040:
        r10 = 1;
        goto L_0x0043;
    L_0x0042:
        r10 = 0;
    L_0x0043:
        if (r6 == 0) goto L_0x004f;
    L_0x0045:
        r11 = r6.intValue();
        r11 = r11 & 2;
        if (r11 == 0) goto L_0x004f;
    L_0x004d:
        r11 = 1;
        goto L_0x0050;
    L_0x004f:
        r11 = 0;
    L_0x0050:
        if (r6 == 0) goto L_0x005c;
    L_0x0052:
        r6 = r6.intValue();
        r6 = r6 & 8;
        if (r6 == 0) goto L_0x005c;
    L_0x005a:
        r6 = 1;
        goto L_0x005d;
    L_0x005c:
        r6 = 0;
    L_0x005d:
        r12 = "dmIDGHlnbA==";
        if (r10 == 0) goto L_0x0068;
    L_0x0061:
        r13 = "dmwHHwxhYw==";
    L_0x0063:
        r13 = defpackage.r13;
        goto L_0x0077;
    L_0x0068:
        if (r6 == 0) goto L_0x006d;
    L_0x006a:
        r13 = "dmx2HwFmbQ==";
        goto L_0x0063;
    L_0x006d:
        if (r11 == 0) goto L_0x0074;
    L_0x006f:
        r13 = defpackage.r12;
        goto L_0x0077;
    L_0x0074:
        r13 = "dmYHHglhZg==";
        goto L_0x0063;
    L_0x0077:
        r14 = new android.widget.LinearLayout;
        r15 = r0.h;
        r14.<init>(r15);
        r14.setOrientation(r8);
        r15 = new android.graphics.drawable.GradientDrawable;
        r8 = android.graphics.drawable.GradientDrawable.Orientation.TL_BR;
        r16 = "dmV+HHxnFg==";
        r16 = defpackage.r16;
        r7 = android.graphics.Color.parseColor(r16);
        r16 = "dmV3HA1nZA==";
        r16 = defpackage.r16;
        r9 = android.graphics.Color.parseColor(r16);
        r7 = new int[]{r7, r9};
        r15.<init>(r8, r7);
        r7 = r0.i;
        r8 = 1098907648; // 0x41800000 float:16.0 double:5.42932517E-315;
        r7 = r7 * r8;
        r15.setCornerRadius(r7);
        r7 = 1066192077; // 0x3f8ccccd float:1.1 double:5.26768877E-315;
        r9 = r0.i;
        r9 = r9 * r7;
        r7 = (int) r9;
        r9 = android.graphics.Color.parseColor(r13);
        r15.setStroke(r7, r9);
        r14.setBackground(r15);
        r7 = r0.i;
        r9 = 1094713344; // 0x41400000 float:12.0 double:5.408602553E-315;
        r15 = r7 * r9;
        r15 = (int) r15;
        r16 = 1092616192; // 0x41200000 float:10.0 double:5.398241246E-315;
        r17 = 1094713344; // 0x41400000 float:12.0 double:5.408602553E-315;
        r9 = r7 * r16;
        r9 = (int) r9;
        r8 = r7 * r17;
        r8 = (int) r8;
        r7 = r7 * r16;
        r7 = (int) r7;
        r14.setPadding(r15, r9, r8, r7);
        r7 = new android.widget.LinearLayout;
        r8 = r0.h;
        r7.<init>(r8);
        r8 = 0;
        r7.setOrientation(r8);
        r9 = 16;
        r7.setGravity(r9);
        r9 = new android.widget.TextView;
        r15 = r0.h;
        r9.<init>(r15);
        if (r2 == 0) goto L_0x00f1;
    L_0x00eb:
        r15 = r2.isEmpty();
        if (r15 == 0) goto L_0x00f3;
    L_0x00f1:
        r15 = 1;
        goto L_0x00fd;
    L_0x00f3:
        r15 = 1;
        r17 = r2.substring(r8, r15);
        r8 = r17.toUpperCase();
        goto L_0x0103;
    L_0x00fd:
        r8 = "AA==";
        r8 = defpackage.r8;
    L_0x0103:
        r9.setText(r8);
        r8 = 1098907648; // 0x41800000 float:16.0 double:5.42932517E-315;
        r9.setTextSize(r8);
        r8 = 0;
        r9.setTypeface(r8, r15);
        r15 = "dhJzaX5sbQ==";
        r17 = defpackage.r15;
        r8 = android.graphics.Color.parseColor(r17);
        r9.setTextColor(r8);
        r8 = 17;
        r9.setGravity(r8);
        r8 = new android.graphics.drawable.GradientDrawable;
        r8.<init>();
        r17 = "dmZyHwhkbA==";
        r17 = defpackage.r17;
        r18 = r2;
        r2 = android.graphics.Color.parseColor(r17);
        r8.setColor(r2);
        r17 = 1102053376; // 0x41b00000 float:22.0 double:5.44486713E-315;
        r2 = r0.i;
        r2 = r2 * r17;
        r8.setCornerRadius(r2);
        r17 = 1067030938; // 0x3f99999a float:1.2 double:5.271833295E-315;
        r2 = r0.i;
        r2 = r2 * r17;
        r2 = (int) r2;
        r17 = "dhZ+FAtmYQ==";
        r17 = defpackage.r17;
        r19 = r4;
        r4 = android.graphics.Color.parseColor(r17);
        r8.setStroke(r2, r4);
        r9.setBackground(r8);
        r2 = new android.widget.LinearLayout$LayoutParams;
        r4 = r0.i;
        r17 = 1109393408; // 0x42200000 float:40.0 double:5.481131706E-315;
        r8 = r4 * r17;
        r8 = (int) r8;
        r4 = r4 * r17;
        r4 = (int) r4;
        r2.<init>(r8, r4);
        r7.addView(r9, r2);
        r2 = new android.widget.LinearLayout;
        r4 = r0.h;
        r2.<init>(r4);
        r4 = 1;
        r2.setOrientation(r4);
        r4 = r0.i;
        r8 = r4 * r16;
        r8 = (int) r8;
        r4 = r4 * r16;
        r4 = (int) r4;
        r9 = 0;
        r2.setPadding(r8, r9, r4, r9);
        r4 = new android.widget.TextView;
        r8 = r0.h;
        r4.<init>(r8);
        r8 = new java.lang.StringBuilder;
        if (r18 == 0) goto L_0x0192;
    L_0x018c:
        r9 = r18.isEmpty();
        if (r9 == 0) goto L_0x019a;
    L_0x0192:
        r9 = "jfyeguHdjcAN4PKM9fS9";
        r9 = defpackage.r9;
        r18 = r9;
    L_0x019a:
        r9 = java.lang.String.valueOf(r18);
        r8.<init>(r9);
        if (r11 == 0) goto L_0x01aa;
    L_0x01a3:
        r9 = "dbbavg==";
        r9 = defpackage.r9;
        goto L_0x01ac;
    L_0x01aa:
        r9 = "";
    L_0x01ac:
        r8.append(r9);
        r8 = r8.toString();
        r4.setText(r8);
        r8 = 1097334784; // 0x41680000 float:14.5 double:5.42155419E-315;
        r4.setTextSize(r8);
        r8 = 1;
        r9 = 0;
        r4.setTypeface(r9, r8);
        r8 = -1;
        r4.setTextColor(r8);
        r2.addView(r4);
        r4 = new android.widget.TextView;
        r9 = r0.h;
        r4.<init>(r9);
        if (r3 == 0) goto L_0x01ea;
    L_0x01d0:
        r9 = r3.isEmpty();
        if (r9 == 0) goto L_0x01d7;
    L_0x01d6:
        goto L_0x01ea;
    L_0x01d7:
        r9 = new java.lang.StringBuilder;
        r17 = "pcvVsxg=";
        r8 = defpackage.r17;
        r9.<init>(r8);
        r9.append(r3);
        r3 = r9.toString();
        goto L_0x01f0;
    L_0x01ea:
        r3 = "jNCeihiM3p+l4PmM6Q3g5I3E9L0=";
        r3 = defpackage.r3;
    L_0x01f0:
        r4.setText(r3);
        r3 = 1094189056; // 0x41380000 float:11.5 double:5.406012226E-315;
        r4.setTextSize(r3);
        r3 = "dm0FbAsUEg==";
        r3 = defpackage.r3;
        r3 = android.graphics.Color.parseColor(r3);
        r4.setTextColor(r3);
        r2.addView(r4);
        r3 = new android.widget.LinearLayout$LayoutParams;
        r4 = -2;
        r8 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r9 = 0;
        r3.<init>(r9, r4, r8);
        r7.addView(r2, r3);
        r14.addView(r7);
        r2 = new android.widget.LinearLayout;
        r3 = r0.h;
        r2.<init>(r3);
        r2.setOrientation(r9);
        r3 = new android.widget.LinearLayout$LayoutParams;
        r7 = -1;
        r3.<init>(r7, r4);
        r7 = 1090519040; // 0x41000000 float:8.0 double:5.38787994E-315;
        r9 = r0.i;
        r9 = r9 * r7;
        r7 = (int) r9;
        r3.topMargin = r7;
        r7 = new android.widget.TextView;
        r9 = r0.h;
        r7.<init>(r9);
        r9 = new java.lang.StringBuilder;
        r17 = "jfOfqeD4jOH0vI39fA0=";
        r21 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r8 = defpackage.r17;
        r9.<init>(r8);
        if (r19 != 0) goto L_0x024d;
    L_0x0246:
        r8 = "jfOfq+D/jP71n43lZs+35g==";
        r8 = defpackage.r8;
        goto L_0x024f;
    L_0x024d:
        r8 = r19;
    L_0x024f:
        r9.append(r8);
        r8 = r9.toString();
        r7.setText(r8);
        r8 = 1093140480; // 0x41280000 float:10.5 double:5.40083157E-315;
        r7.setTextSize(r8);
        if (r10 == 0) goto L_0x0267;
    L_0x0260:
        r9 = "dhICbAwUEg==";
    L_0x0262:
        r9 = defpackage.r9;
        goto L_0x0274;
    L_0x0267:
        if (r6 == 0) goto L_0x026c;
    L_0x0269:
        r9 = "dhIFbA0UYQ==";
        goto L_0x0262;
    L_0x026c:
        if (r11 == 0) goto L_0x0271;
    L_0x026e:
        r9 = "dmIDaA8XYw==";
        goto L_0x0262;
    L_0x0271:
        r9 = "dhICaA5tFQ==";
        goto L_0x0262;
    L_0x0274:
        r9 = android.graphics.Color.parseColor(r9);
        r7.setTextColor(r9);
        r9 = new android.graphics.drawable.GradientDrawable;
        r9.<init>();
        if (r10 == 0) goto L_0x0289;
    L_0x0282:
        r6 = "dmYDHApkEg==";
    L_0x0284:
        r6 = defpackage.r6;
        goto L_0x0296;
    L_0x0289:
        if (r6 == 0) goto L_0x028e;
    L_0x028b:
        r6 = "dmYCHA1kbQ==";
        goto L_0x0284;
    L_0x028e:
        if (r11 == 0) goto L_0x0293;
    L_0x0290:
        r6 = "dmV2HwBnZA==";
        goto L_0x0284;
    L_0x0293:
        r6 = "dmZ+HwhkZg==";
        goto L_0x0284;
    L_0x0296:
        r6 = android.graphics.Color.parseColor(r6);
        r9.setColor(r6);
        r6 = r0.i;
        r10 = 1096810496; // 0x41600000 float:14.0 double:5.41896386E-315;
        r6 = r6 * r10;
        r9.setCornerRadius(r6);
        r6 = r0.i;
        r6 = r6 * r21;
        r6 = (int) r6;
        r11 = android.graphics.Color.parseColor(r13);
        r9.setStroke(r6, r11);
        r7.setBackground(r9);
        r6 = r0.i;
        r9 = r6 * r16;
        r9 = (int) r9;
        r11 = 1082130432; // 0x40800000 float:4.0 double:5.34643471E-315;
        r13 = r6 * r11;
        r13 = (int) r13;
        r22 = 1096810496; // 0x41600000 float:14.0 double:5.41896386E-315;
        r10 = r6 * r16;
        r10 = (int) r10;
        r6 = r6 * r11;
        r6 = (int) r6;
        r7.setPadding(r9, r13, r10, r6);
        r2.addView(r7);
        r6 = new android.widget.TextView;
        r7 = r0.h;
        r6.<init>(r7);
        r7 = new java.lang.StringBuilder;
        r9 = "jfOfqeDyjPL1ko3lnorh1m5m";
        r9 = defpackage.r9;
        r7.<init>(r9);
        if (r5 != 0) goto L_0x02e7;
    L_0x02e1:
        r5 = "je6fp+DkdJ+o4dSM//S8";
        r5 = defpackage.r5;
    L_0x02e7:
        r7.append(r5);
        r5 = r7.toString();
        r6.setText(r5);
        r6.setTextSize(r8);
        r5 = defpackage.r15;
        r5 = android.graphics.Color.parseColor(r5);
        r6.setTextColor(r5);
        r5 = new android.graphics.drawable.GradientDrawable;
        r5.<init>();
        r7 = "dmZ0HH1kYQ==";
        r7 = defpackage.r7;
        r7 = android.graphics.Color.parseColor(r7);
        r5.setColor(r7);
        r7 = r0.i;
        r7 = r7 * r22;
        r5.setCornerRadius(r7);
        r7 = r0.i;
        r7 = r7 * r21;
        r7 = (int) r7;
        r9 = defpackage.r12;
        r9 = android.graphics.Color.parseColor(r9);
        r5.setStroke(r7, r9);
        r6.setBackground(r5);
        r5 = r0.i;
        r7 = r5 * r16;
        r7 = (int) r7;
        r9 = r5 * r11;
        r9 = (int) r9;
        r10 = r5 * r16;
        r10 = (int) r10;
        r5 = r5 * r11;
        r5 = (int) r5;
        r6.setPadding(r7, r9, r10, r5);
        r5 = new android.widget.LinearLayout$LayoutParams;
        r5.<init>(r4, r4);
        r4 = r0.i;
        r7 = 1086324736; // 0x40c00000 float:6.0 double:5.367157323E-315;
        r9 = r4 * r7;
        r9 = (int) r9;
        r4 = r4 * r7;
        r4 = (int) r4;
        r10 = 0;
        r5.setMargins(r9, r10, r4, r10);
        r2.addView(r6, r5);
        r14.addView(r2, r3);
        r2 = new android.widget.TextView;
        r3 = r0.h;
        r2.<init>(r3);
        r3 = new java.lang.StringBuilder;
        r4 = "HBB8DQ==";
        r4 = defpackage.r4;
        r3.<init>(r4);
        r3.append(r1);
        r1 = r3.toString();
        r2.setText(r1);
        r2.setTextSize(r8);
        r1 = "dm1ybAsXbA==";
        r1 = defpackage.r1;
        r1 = android.graphics.Color.parseColor(r1);
        r2.setTextColor(r1);
        r1 = r0.i;
        r1 = r1 * r7;
        r1 = (int) r1;
        r9 = 0;
        r2.setPadding(r9, r1, r9, r9);
        r14.addView(r2);
        return r14;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.Admin.corsewasky.f.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
