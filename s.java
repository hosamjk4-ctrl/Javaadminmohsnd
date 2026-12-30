package com.Admin.corsewasky;

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.widget.TextView;
import defpackage.g;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

class s implements Runnable {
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

    s(t tVar, String str, Activity activity, TextView textView, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, HashMap hashMap3, HashMap hashMap4, HashMap hashMap5, HashMap hashMap6, HashMap hashMap7, HashMap hashMap8, HashMap hashMap9, HashMap hashMap10, SharedPreferences sharedPreferences, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, Runnable runnable, Runnable runnable2) {
        this.a = tVar;
        this.b = str;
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

    public void run() {
        try {
            StringBuilder stringBuilder = new StringBuilder("http://mohand2026.atwebpages.com/get_users.php?key=");
            stringBuilder.append(Uri.encode(this.b));
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(stringBuilder.toString()).openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(15000);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
            stringBuilder = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    bufferedReader.close();
                    JSONArray optJSONArray = new JSONObject(stringBuilder.toString()).optJSONArray("users");
                    Activity activity = this.c;
                    ArrayList arrayList = this.e;
                    HashMap hashMap = this.f;
                    HashMap hashMap2 = this.g;
                    HashMap hashMap3 = this.h;
                    HashMap hashMap4 = this.i;
                    HashMap hashMap5 = this.j;
                    HashMap hashMap6 = this.k;
                    HashMap hashMap7 = this.l;
                    HashMap hashMap8 = this.m;
                    HashMap hashMap9 = this.n;
                    HashMap hashMap10 = this.o;
                    TextView textView = this.d;
                    SharedPreferences sharedPreferences = this.p;
                    TextView textView2 = this.q;
                    TextView textView3 = this.r;
                    TextView textView4 = this.s;
                    TextView textView5 = this.t;
                    TextView textView6 = this.u;
                    TextView textView7 = this.v;
                    activity.runOnUiThread(new p(this, arrayList, hashMap, hashMap2, hashMap3, hashMap4, hashMap5, hashMap6, hashMap7, hashMap8, hashMap9, hashMap10, textView, optJSONArray, sharedPreferences, textView2, textView3, textView4, textView5, textView6, textView7, this.w, this.x, activity));
                    return;
                }
                stringBuilder.append(readLine);
            }
        } catch (Exception unused) {
            this.c.runOnUiThread(new q(this, this.d));
        }
    }
}
