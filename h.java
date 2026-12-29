/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.widget.AdapterView
 *  android.widget.AdapterView$OnItemClickListener
 *  android.widget.EditText
 *  android.widget.ListAdapter
 *  android.widget.ListView
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.HashMap
 */
package com.Admin.corsewasky;

import android.app.Activity;
import android.app.Dialog;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.Admin.corsewasky.AdminqActivity;
import com.Admin.corsewasky.f;
import com.Admin.corsewasky.g;
import java.util.ArrayList;
import java.util.HashMap;

class h
implements Runnable {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ int[] b;
    private final /* synthetic */ ArrayList c;
    private final /* synthetic */ HashMap d;
    private final /* synthetic */ HashMap e;
    private final /* synthetic */ String[] f;
    private final /* synthetic */ ListView g;
    private final /* synthetic */ HashMap h;
    private final /* synthetic */ HashMap i;
    private final /* synthetic */ HashMap j;
    private final /* synthetic */ HashMap k;
    private final /* synthetic */ Activity l;
    private final /* synthetic */ float m;
    private final /* synthetic */ EditText n;
    private final /* synthetic */ Dialog o;

    h(AdminqActivity adminqActivity, int[] arrn, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, String[] arrstring, ListView listView, HashMap hashMap3, HashMap hashMap4, HashMap hashMap5, HashMap hashMap6, Activity activity, float f2, EditText editText, Dialog dialog) {
        this.a = adminqActivity;
        this.b = arrn;
        this.c = arrayList;
        this.d = hashMap;
        this.e = hashMap2;
        this.f = arrstring;
        this.g = listView;
        this.h = hashMap3;
        this.i = hashMap4;
        this.j = hashMap5;
        this.k = hashMap6;
        this.l = activity;
        this.m = f2;
        this.n = editText;
        this.o = dialog;
    }

    public void run() {
        ArrayList arrayList = new ArrayList();
        int n2 = this.b[0];
        int n3 = n2 == 0 ? 0 : 1 << n2 - 1;
        int n4 = 0;
        do {
            if (n4 >= this.c.size()) {
                this.g.setAdapter((ListAdapter)new f(this, arrayList, this.h, this.i, this.j, this.k, this.d, this.l, this.m));
                this.g.setOnItemClickListener((AdapterView.OnItemClickListener)new g(this, arrayList, this.n, this.o, this.l));
                return;
            }
            ArrayList arrayList2 = arrayList;
            String string = (String)this.c.get(n4);
            Integer n5 = (Integer)this.d.get((Object)string);
            if (n3 == 0 || n5 == null || (n3 & n5) != 0) {
                String string2 = (String)this.e.get((Object)string);
                if (this.f[0].isEmpty() || string2 != null && string2.contains((CharSequence)this.f[0])) {
                    arrayList2.add((Object)string);
                }
            }
            ++n4;
            arrayList = arrayList2;
        } while (true);
    }
}

