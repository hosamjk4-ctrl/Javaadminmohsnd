package com.Admin.corsewasky;

import android.app.Activity;
import android.app.Dialog;
import android.widget.EditText;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;

class h implements Runnable {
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

    h(AdminqActivity adminqActivity, int[] iArr, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, String[] strArr, ListView listView, HashMap hashMap3, HashMap hashMap4, HashMap hashMap5, HashMap hashMap6, Activity activity, float f, EditText editText, Dialog dialog) {
        this.a = adminqActivity;
        this.b = iArr;
        this.c = arrayList;
        this.d = hashMap;
        this.e = hashMap2;
        this.f = strArr;
        this.g = listView;
        this.h = hashMap3;
        this.i = hashMap4;
        this.j = hashMap5;
        this.k = hashMap6;
        this.l = activity;
        this.m = f;
        this.n = editText;
        this.o = dialog;
    }

    public void run() {
        ArrayList arrayList = new ArrayList();
        int i = this.b[0];
        if (i == 0) {
            i = 0;
        } else {
            i = 1 << (i - 1);
        }
        int i2 = 0;
        while (i2 < this.c.size()) {
            ArrayList arrayList2 = arrayList;
            String str = (String) this.c.get(i2);
            Integer num = (Integer) this.d.get(str);
            if (i == 0 || num == null || (num.intValue() & i) != 0) {
                String str2 = (String) this.e.get(str);
                if (this.f[0].isEmpty() || (str2 != null && str2.contains(this.f[0]))) {
                    arrayList2.add(str);
                }
            }
            i2++;
            arrayList = arrayList2;
        }
        this.g.setAdapter(new f(this, arrayList, this.h, this.i, this.j, this.k, this.d, this.l, this.m));
        ListView listView = this.g;
        g gVar = new g(this, arrayList, this.n, this.o, this.l);
        listView.setOnItemClickListener(gVar);
    }
}
