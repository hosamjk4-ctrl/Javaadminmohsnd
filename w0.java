package com.Admin.corsewasky;

import android.app.Activity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemLongClickListener;
import android.widget.Toast;
import defpackage.g;
import java.util.HashMap;

class w0 implements OnItemLongClickListener {
    final /* synthetic */ AdminqActivity a;
    private final /* synthetic */ HashMap b;
    private final /* synthetic */ Activity c;
    private final /* synthetic */ HashMap d;
    private final /* synthetic */ o0 e;

    w0(AdminqActivity adminqActivity, HashMap hashMap, Activity activity, HashMap hashMap2, o0 o0Var) {
        this.a = adminqActivity;
        this.b = hashMap;
        this.c = activity;
        this.d = hashMap2;
        this.e = o0Var;
    }

    public boolean onItemLongClick(AdapterView adapterView, View view, int i, long j) {
        String valueOf = String.valueOf(adapterView.getItemAtPosition(i));
        Integer num = (Integer) this.b.get(valueOf);
        if (num == null || (num.intValue() & 1) == 0) {
            Toast.makeText(this.c, "المسح للمنتظرين بس", 0).show();
            return true;
        }
        String str = (String) this.d.get(valueOf);
        o0 o0Var = this.e;
        StringBuilder stringBuilder = new StringBuilder("مسح ");
        if (str == null || str.isEmpty()) {
            str = valueOf;
        }
        stringBuilder.append(str);
        stringBuilder.append(" من الانتظار؟ هتلاقيه في المحذوفات.");
        o0Var.a(valueOf, stringBuilder.toString());
        return true;
    }
}
