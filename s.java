/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.SharedPreferences
 *  android.net.Uri
 *  android.widget.TextView
 *  java.io.BufferedReader
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.Reader
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.net.HttpURLConnection
 *  java.net.URL
 *  java.net.URLConnection
 *  java.util.ArrayList
 *  java.util.HashMap
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.widget.TextView;
import com.Admin.corsewasky.p;
import com.Admin.corsewasky.q;
import com.Admin.corsewasky.t;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

class s
implements Runnable {
    final /* synthetic */ t a;
    private final /* synthetic */ String b;
    private final /* synthetic */ Activity c;
    private final /* synthetic */ TextView d;
    private final /* synthetic */ ArrayList e;
    private final /* synthetic */ HashMap f;
    private final /* synthetic */ HashMap g;
    private final /* synthetic */ HashMap h;
    private final /* synthetic */ HashMap i;
    private final /* synthetic */ HashMap j;
    private final /* synthetic */ HashMap k;
    private final /* synthetic */ HashMap l;
    private final /* synthetic */ HashMap m;
    private final /* synthetic */ HashMap n;
    private final /* synthetic */ HashMap o;
    private final /* synthetic */ SharedPreferences p;
    private final /* synthetic */ TextView q;
    private final /* synthetic */ TextView r;
    private final /* synthetic */ TextView s;
    private final /* synthetic */ TextView t;
    private final /* synthetic */ TextView u;
    private final /* synthetic */ TextView v;
    private final /* synthetic */ Runnable w;
    private final /* synthetic */ Runnable x;

    s(t t2, String string, Activity activity, TextView textView, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, HashMap hashMap3, HashMap hashMap4, HashMap hashMap5, HashMap hashMap6, HashMap hashMap7, HashMap hashMap8, HashMap hashMap9, HashMap hashMap10, SharedPreferences sharedPreferences, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, Runnable runnable, Runnable runnable2) {
        this.a = t2;
        this.b = string;
        this.c = activity;
        this.d = textView;
        this.e = arrayList;
        this.f = hashMap;
        this.g = hashMap2;
        this.h = hashMap3;
        this.i = hashMap4;
        this.j = hashMap5;
        this.k = hashMap6;
        this.l = hashMap7;
        this.m = hashMap8;
        this.n = hashMap9;
        this.o = hashMap10;
        this.p = sharedPreferences;
        this.q = textView2;
        this.r = textView3;
        this.s = textView4;
        this.t = textView5;
        this.u = textView6;
        this.v = textView7;
        this.w = runnable;
        this.x = runnable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void run() {
        try {
            StringBuilder stringBuilder = new StringBuilder(g.a("PSAyXQJ6eytCUDQ6Ih8IZ2JoTEwiMSRdWTIxNQNbOjlpSl0hCzNeXScnaF1QJWstSEFo"));
            stringBuilder.append(Uri.encode((String)this.b));
            HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(stringBuilder.toString()).openConnection();
            httpURLConnection.setRequestMethod(g.a("EhES"));
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(15000);
            BufferedReader bufferedReader = new BufferedReader((Reader)new InputStreamReader(httpURLConnection.getInputStream(), g.a("AAAAAAA=")));
            StringBuilder stringBuilder2 = new StringBuilder();
            do {
                String string;
                if ((string = bufferedReader.readLine()) == null) {
                    bufferedReader.close();
                    JSONArray jSONArray = new JSONObject(stringBuilder2.toString()).optJSONArray(g.a("ICcjX0s="));
                    Activity activity = this.c;
                    p p2 = new p(this, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.d, jSONArray, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, activity);
                    activity.runOnUiThread((Runnable)p2);
                    return;
                }
                stringBuilder2.append(string);
            } while (true);
        }
        catch (Exception exception) {
            this.c.runOnUiThread((Runnable)new q(this, this.d));
            return;
        }
    }
}

