package com.Admin.corsewasky;

import android.app.Activity;
import android.content.SharedPreferences;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;

class t implements Runnable {
    final /* synthetic */ AdminqActivity a;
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

    t(AdminqActivity adminqActivity, String str, Activity activity, TextView textView, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, HashMap hashMap3, HashMap hashMap4, HashMap hashMap5, HashMap hashMap6, HashMap hashMap7, HashMap hashMap8, HashMap hashMap9, HashMap hashMap10, SharedPreferences sharedPreferences, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, Runnable runnable, Runnable runnable2) {
        this.a = adminqActivity;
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
        String str = this.b;
        Activity activity = this.c;
        TextView textView = this.d;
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
        SharedPreferences sharedPreferences = this.p;
        TextView textView2 = this.q;
        TextView textView3 = this.r;
        TextView textView4 = this.s;
        TextView textView5 = this.t;
        TextView textView6 = this.u;
        TextView textView7 = textView2;
        textView2 = textView4;
        textView4 = textView6;
        new Thread(new s(this, str, activity, textView, arrayList, hashMap, hashMap2, hashMap3, hashMap4, hashMap5, hashMap6, hashMap7, hashMap8, hashMap9, hashMap10, sharedPreferences, textView7, textView3, textView2, textView5, textView4, this.v, this.w, this.x)).start();
    }
}
