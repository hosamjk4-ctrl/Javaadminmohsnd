package com.Admin.corsewasky;

import android.app.Activity;

class k implements Runnable {
    final /* synthetic */ l a;
    private final /* synthetic */ String b;
    private final /* synthetic */ String c;
    private final /* synthetic */ String d;
    private final /* synthetic */ String e;
    private final /* synthetic */ String f;
    private final /* synthetic */ String g;
    private final /* synthetic */ long h;
    private final /* synthetic */ boolean i;
    private final /* synthetic */ String j;
    private final /* synthetic */ String k;
    private final /* synthetic */ String l;
    private final /* synthetic */ Activity m;
    private final /* synthetic */ Runnable[] n;

    k(l lVar, String str, String str2, String str3, String str4, String str5, String str6, long j, boolean z, String str7, String str8, String str9, Activity activity, Runnable[] runnableArr) {
        this.a = lVar;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = j;
        this.i = z;
        this.j = str7;
        this.k = str8;
        this.l = str9;
        this.m = activity;
        this.n = runnableArr;
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:14:0x01a1 */
    /* JADX WARNING: Can't wrap try/catch for region: R(5:12|13|14|15|24) */
    public void run() {
        /*
        r7 = this;
        r0 = "BRsVeQ==";
        r1 = "AAAAAAA=";
        r2 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x01bf }
        r3 = "PjE/EA==";
        r3 = defpackage.r3;	 Catch:{ Exception -> 0x01bf }
        r2.<init>(r3);	 Catch:{ Exception -> 0x01bf }
        r3 = r7.b;	 Catch:{ Exception -> 0x01bf }
        r3 = android.net.Uri.encode(r3);	 Catch:{ Exception -> 0x01bf }
        r2.append(r3);	 Catch:{ Exception -> 0x01bf }
        r3 = "cyQuQlYwCy1IQWg=";
        r3 = defpackage.r3;	 Catch:{ Exception -> 0x01bf }
        r2.append(r3);	 Catch:{ Exception -> 0x01bf }
        r3 = r7.c;	 Catch:{ Exception -> 0x01bf }
        r3 = android.net.Uri.encode(r3);	 Catch:{ Exception -> 0x01bf }
        r2.append(r3);	 Catch:{ Exception -> 0x01bf }
        r3 = "cyQqTFE7CyhMVTBp";
        r3 = defpackage.r3;	 Catch:{ Exception -> 0x01bf }
        r2.append(r3);	 Catch:{ Exception -> 0x01bf }
        r3 = r7.d;	 Catch:{ Exception -> 0x01bf }
        r3 = android.net.Uri.encode(r3);	 Catch:{ Exception -> 0x01bf }
        r2.append(r3);	 Catch:{ Exception -> 0x01bf }
        r3 = "cycjQV02ICNJezohNF5daA==";
        r3 = defpackage.r3;	 Catch:{ Exception -> 0x01bf }
        r2.append(r3);	 Catch:{ Exception -> 0x01bf }
        r3 = r7.e;	 Catch:{ Exception -> 0x01bf }
        r3 = android.net.Uri.encode(r3);	 Catch:{ Exception -> 0x01bf }
        r2.append(r3);	 Catch:{ Exception -> 0x01bf }
        r3 = "cycyTEwgJ3s=";
        r3 = defpackage.r3;	 Catch:{ Exception -> 0x01bf }
        r2.append(r3);	 Catch:{ Exception -> 0x01bf }
        r3 = r7.f;	 Catch:{ Exception -> 0x01bf }
        r3 = android.net.Uri.encode(r3);	 Catch:{ Exception -> 0x01bf }
        r2.append(r3);	 Catch:{ Exception -> 0x01bf }
        r3 = "cyQqTFZo";
        r3 = defpackage.r3;	 Catch:{ Exception -> 0x01bf }
        r2.append(r3);	 Catch:{ Exception -> 0x01bf }
        r3 = r7.g;	 Catch:{ Exception -> 0x01bf }
        r3 = android.net.Uri.encode(r3);	 Catch:{ Exception -> 0x01bf }
        r2.append(r3);	 Catch:{ Exception -> 0x01bf }
        r3 = "czE+XVEnMTVsTGg=";
        r3 = defpackage.r3;	 Catch:{ Exception -> 0x01bf }
        r2.append(r3);	 Catch:{ Exception -> 0x01bf }
        r3 = r7.h;	 Catch:{ Exception -> 0x01bf }
        r2.append(r3);	 Catch:{ Exception -> 0x01bf }
        r3 = "czYnQ1YwMHs=";
        r3 = defpackage.r3;	 Catch:{ Exception -> 0x01bf }
        r2.append(r3);	 Catch:{ Exception -> 0x01bf }
        r3 = r7.i;	 Catch:{ Exception -> 0x01bf }
        if (r3 == 0) goto L_0x0094;
    L_0x008d:
        r3 = "ZA==";
    L_0x008f:
        r3 = defpackage.r3;	 Catch:{ Exception -> 0x01bf }
        goto L_0x0097;
    L_0x0094:
        r3 = "ZQ==";
        goto L_0x008f;
    L_0x0097:
        r2.append(r3);	 Catch:{ Exception -> 0x01bf }
        r2 = r2.toString();	 Catch:{ Exception -> 0x01bf }
        r3 = new java.net.URL;	 Catch:{ Exception -> 0x01bf }
        r4 = "PSAyXQJ6eytCUDQ6Ih8IZ2JoTEwiMSRdWTIxNQNbOjlpXlkjMWhdUCU=";
        r4 = defpackage.r4;	 Catch:{ Exception -> 0x01bf }
        r3.<init>(r4);	 Catch:{ Exception -> 0x01bf }
        r3 = r3.openConnection();	 Catch:{ Exception -> 0x01bf }
        r3 = (java.net.HttpURLConnection) r3;	 Catch:{ Exception -> 0x01bf }
        r4 = defpackage.r0;	 Catch:{ Exception -> 0x01bf }
        r3.setRequestMethod(r4);	 Catch:{ Exception -> 0x01bf }
        r4 = 1;
        r3.setDoOutput(r4);	 Catch:{ Exception -> 0x01bf }
        r5 = 15000; // 0x3a98 float:2.102E-41 double:7.411E-320;
        r3.setConnectTimeout(r5);	 Catch:{ Exception -> 0x01bf }
        r3.setReadTimeout(r5);	 Catch:{ Exception -> 0x01bf }
        r5 = r3.getOutputStream();	 Catch:{ Exception -> 0x01bf }
        r6 = defpackage.r1;	 Catch:{ Exception -> 0x01bf }
        r2 = r2.getBytes(r6);	 Catch:{ Exception -> 0x01bf }
        r5.write(r2);	 Catch:{ Exception -> 0x01bf }
        r5.flush();	 Catch:{ Exception -> 0x01bf }
        r5.close();	 Catch:{ Exception -> 0x01bf }
        r2 = new java.io.BufferedReader;	 Catch:{ Exception -> 0x01bf }
        r5 = new java.io.InputStreamReader;	 Catch:{ Exception -> 0x01bf }
        r3 = r3.getInputStream();	 Catch:{ Exception -> 0x01bf }
        r6 = defpackage.r1;	 Catch:{ Exception -> 0x01bf }
        r5.<init>(r3, r6);	 Catch:{ Exception -> 0x01bf }
        r2.<init>(r5);	 Catch:{ Exception -> 0x01bf }
        r3 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x01bf }
        r3.<init>();	 Catch:{ Exception -> 0x01bf }
    L_0x00ee:
        r5 = r2.readLine();	 Catch:{ Exception -> 0x01bf }
        if (r5 != 0) goto L_0x01ba;
    L_0x00f4:
        r2.close();	 Catch:{ Exception -> 0x01bf }
        r2 = "JiElTl0mJw==";
        r2 = defpackage.r2;	 Catch:{ Exception -> 0x01bf }
        r5 = new org.json.JSONObject;	 Catch:{ Exception -> 0x01bf }
        r3 = r3.toString();	 Catch:{ Exception -> 0x01bf }
        r5.<init>(r3);	 Catch:{ Exception -> 0x01bf }
        r3 = "JiAnWU0m";
        r3 = defpackage.r3;	 Catch:{ Exception -> 0x01bf }
        r3 = r5.optString(r3);	 Catch:{ Exception -> 0x01bf }
        r2 = r2.equals(r3);	 Catch:{ Exception -> 0x01bf }
        if (r2 == 0) goto L_0x01ae;
    L_0x0116:
        r2 = new java.net.URL;	 Catch:{ Exception -> 0x01a1 }
        r3 = "PSAyXQJ6eytCUDQ6Ih8IZ2JoTEwiMSRdWTIxNQNbOjlpTEglejZFSA==";
        r3 = defpackage.r3;	 Catch:{ Exception -> 0x01a1 }
        r2.<init>(r3);	 Catch:{ Exception -> 0x01a1 }
        r2 = r2.openConnection();	 Catch:{ Exception -> 0x01a1 }
        r2 = (java.net.HttpURLConnection) r2;	 Catch:{ Exception -> 0x01a1 }
        r0 = defpackage.r0;	 Catch:{ Exception -> 0x01a1 }
        r2.setRequestMethod(r0);	 Catch:{ Exception -> 0x01a1 }
        r2.setDoOutput(r4);	 Catch:{ Exception -> 0x01a1 }
        r0 = 10000; // 0x2710 float:1.4013E-41 double:4.9407E-320;
        r2.setConnectTimeout(r0);	 Catch:{ Exception -> 0x01a1 }
        r2.setReadTimeout(r0);	 Catch:{ Exception -> 0x01a1 }
        r0 = r2.getOutputStream();	 Catch:{ Exception -> 0x01a1 }
        r3 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x01a1 }
        r4 = "NDcyRFc7aSpCX3M/I1QF";
        r4 = defpackage.r4;	 Catch:{ Exception -> 0x01a1 }
        r3.<init>(r4);	 Catch:{ Exception -> 0x01a1 }
        r4 = r7.j;	 Catch:{ Exception -> 0x01a1 }
        r4 = android.net.Uri.encode(r4);	 Catch:{ Exception -> 0x01a1 }
        r3.append(r4);	 Catch:{ Exception -> 0x01a1 }
        r4 = "cyA/XV1o";
        r4 = defpackage.r4;	 Catch:{ Exception -> 0x01a1 }
        r3.append(r4);	 Catch:{ Exception -> 0x01a1 }
        r4 = r7.k;	 Catch:{ Exception -> 0x01a1 }
        r3.append(r4);	 Catch:{ Exception -> 0x01a1 }
        r4 = "cyAjVUxo";
        r4 = defpackage.r4;	 Catch:{ Exception -> 0x01a1 }
        r3.append(r4);	 Catch:{ Exception -> 0x01a1 }
        r4 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x01a1 }
        r5 = r7.l;	 Catch:{ Exception -> 0x01a1 }
        r5 = java.lang.String.valueOf(r5);	 Catch:{ Exception -> 0x01a1 }
        r4.<init>(r5);	 Catch:{ Exception -> 0x01a1 }
        r5 = "b3Q=";
        r5 = defpackage.r5;	 Catch:{ Exception -> 0x01a1 }
        r4.append(r5);	 Catch:{ Exception -> 0x01a1 }
        r5 = r7.d;	 Catch:{ Exception -> 0x01a1 }
        r4.append(r5);	 Catch:{ Exception -> 0x01a1 }
        r4 = r4.toString();	 Catch:{ Exception -> 0x01a1 }
        r4 = android.net.Uri.encode(r4);	 Catch:{ Exception -> 0x01a1 }
        r3.append(r4);	 Catch:{ Exception -> 0x01a1 }
        r3 = r3.toString();	 Catch:{ Exception -> 0x01a1 }
        r1 = defpackage.r1;	 Catch:{ Exception -> 0x01a1 }
        r1 = r3.getBytes(r1);	 Catch:{ Exception -> 0x01a1 }
        r0.write(r1);	 Catch:{ Exception -> 0x01a1 }
        r0.close();	 Catch:{ Exception -> 0x01a1 }
        r2.getResponseCode();	 Catch:{ Exception -> 0x01a1 }
    L_0x01a1:
        r0 = r7.m;	 Catch:{ Exception -> 0x01bf }
        r1 = new com.Admin.corsewasky.i;	 Catch:{ Exception -> 0x01bf }
        r2 = r7.n;	 Catch:{ Exception -> 0x01bf }
        r1.<init>(r7, r2);	 Catch:{ Exception -> 0x01bf }
        r0.runOnUiThread(r1);	 Catch:{ Exception -> 0x01bf }
        goto L_0x01c9;
    L_0x01ae:
        r0 = new java.lang.Exception;	 Catch:{ Exception -> 0x01bf }
        r1 = "JzEsSFshMSI=";
        r1 = defpackage.r1;	 Catch:{ Exception -> 0x01bf }
        r0.<init>(r1);	 Catch:{ Exception -> 0x01bf }
        throw r0;	 Catch:{ Exception -> 0x01bf }
    L_0x01ba:
        r3.append(r5);	 Catch:{ Exception -> 0x01bf }
        goto L_0x00ee;
    L_0x01bf:
        r0 = r7.m;
        r1 = new com.Admin.corsewasky.j;
        r1.<init>(r7, r0);
        r0.runOnUiThread(r1);
    L_0x01c9:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.Admin.corsewasky.k.run():void");
    }
}
